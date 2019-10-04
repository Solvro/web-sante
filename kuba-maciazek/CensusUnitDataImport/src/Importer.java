import java.io.File;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Importer {
    public static final String USER = "root";
    public static final String PASSWORD = "";

    public static final String DB_NAME = "limesurvey";
    public static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/" + DB_NAME + "?serverTimezone=UTC";

    private final String SCHEMA = "census_unit_data";
    private final String TABLE_REGIONS = SCHEMA + "." + "Regions";
    private final String TABLE_PROVINCE = SCHEMA + "." + "Provinces";
    private final String TABLE_DISTRICT = SCHEMA + "." + "Districts";
    private final String TABLE_LLG = SCHEMA + "." + "LLGs";
    private final String TABLE_WARD = SCHEMA + "." + "Wards";
    private final String TABLE_CENSUS_UNIT = SCHEMA + "." + "Census_Units";

    private final String COLUMN_NAME = "Name";
    private final String COLUMN_REGION = "Region";
    private final String COLUMN_PROVINCE = "Province";
    private final String COLUMN_DISTRICT = "District";
    private final String COLUMN_LLG = "LLG";
    private final String COLUMN_WARD = "Ward";
    private final String COLUMN_CENSUS_UNIT = "Census_Unit";
    private final String COLUMN_HOUSEHOLDS = "Household";
    private final String COLUMN_MALE = "Males";
    private final String COLUMN_FEMALE = "Females";
    private final String COLUMN_U18 = "U18";
    private final String COLUMN_18A = "18A";
    private final String COLUMN_PERSON = "Person";
    private final String COLUMN_K20_p_HEAD = "K20_p_Head";

    public void importToDatabase(String path) {
        File file = new File(path);
        Scanner sc = null;
        try {
            sc = new Scanner(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        if(sc == null) {
            return;
        }

        Connection connection = null;
        Statement statement = null;
        try {
            connection = DriverManager.getConnection(CONNECTION_STRING, USER, PASSWORD);
            statement = connection.createStatement();

            instantiateTables(statement);

            String prov = "", dis = "", llg = "", war = "";
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] record = line.split(";");

                int i = 0;
                while (record[i].equals("")) {
                    i++;
                }

                switch (i) {
                    case 0: {
                        prov = record[0].split("\\.")[0];
                        insertToProvinces(statement, prov, record[0].split("\\.")[1]);
                    } break;
                    case 1: {
                        dis = record[1].split("\\.")[0];
                        insertToDistricts(statement, prov, dis, record[1].split("\\.")[1]);
                    } break;
                    case 2: {
                        llg = record[2].split("\\.")[0];
                        insertToLLGs(statement, prov, dis, llg, record[2].split("\\.")[1]);
                    } break;
                    case 3: {
                        war = record[3].split("\\.")[0];
                        insertToWards(statement, prov, dis, llg, war, record[3].split("\\.")[1]);
                    } break;
                    case 4: {
                        try {
                            insertToCensusUnits(statement, prov, dis, llg, war, record[4].split("\\.")[0],
                                    record[4].split("\\.")[1],
                                    Integer.parseInt(record[5]),
                                    Integer.parseInt(record[6]),
                                    Integer.parseInt(record[7]),
                                    Integer.parseInt(record[8]),
                                    Integer.parseInt(record[9]),
                                    Integer.parseInt(record[10]),
                                    Integer.parseInt(record[11]));
                        } catch (ArrayIndexOutOfBoundsException exception) {
                            System.err.println(exception.getMessage());
                            System.err.println("Uncorrect census data: prov|" + prov + " dis|" + dis + " llg|" + llg +
                                    " ward|" + war + " record| " + record[4]);
                        }
                    } break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                statement.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void insertToProvinces(Statement statement, String provinceCode, String provinceName) throws SQLException{
        System.out.println("prov: " + provinceCode + ", name: " + provinceName);

        statement.execute("INSERT INTO " + TABLE_PROVINCE +
                " (" + COLUMN_PROVINCE + ", " +
                COLUMN_NAME +
                ") VALUES (\"" + provinceCode + "\", \"" + provinceName + "\")");
    }

    private void insertToDistricts(Statement statement, String provinceCode, String districtCode, String districtName) throws SQLException{
        System.out.println("prov: " + provinceCode + ", dis: " + districtCode + ", name: " + districtName);
        statement.execute("INSERT INTO " + TABLE_DISTRICT +
                " (" + COLUMN_PROVINCE + ", " +
                COLUMN_DISTRICT + ", " +
                COLUMN_NAME +
                ") VALUES (\"" + provinceCode + "\", \"" + districtCode + "\", \"" + districtName + "\")");
    }

    private void insertToLLGs(Statement statement, String provinceCode, String districtCode, String llgCode, String llgName) throws SQLException{
        System.out.println("prov: " + provinceCode + ", dis: " + districtCode + ", llg: " + llgCode + ", name: " + llgName);
        statement.execute("INSERT INTO " + TABLE_LLG +
                " (" + COLUMN_PROVINCE + ", " +
                COLUMN_DISTRICT + ", " +
                COLUMN_LLG + ", " +
                COLUMN_NAME +
                ") VALUES (\"" + provinceCode + "\", \"" + districtCode + "\", \"" + llgCode + "\", \"" + llgName + "\")");
    }

    private void insertToWards(Statement statement, String provinceCode, String districtCode, String llgCode, String wardCode, String wardName) throws SQLException{
        System.out.println("prov: " + provinceCode + ", dis: " + districtCode + ", llg: " + llgCode + ", ward: " + wardCode + ", name: " + wardName);
        statement.execute("INSERT INTO " + TABLE_WARD +
                " (" + COLUMN_PROVINCE + ", " +
                COLUMN_DISTRICT + ", " +
                COLUMN_LLG + ", " +
                COLUMN_WARD + ", " +
                COLUMN_NAME +
                ") VALUES (\"" + provinceCode + "\", \"" + districtCode + "\", \"" + llgCode + "\", \"" + wardCode + "\", \"" + wardName + "\")");
    }

    private void insertToCensusUnits(Statement statement, String provinceCode, String districtCode, String llgCode, String wardCode,
                                    String censusCode, String censusName, int houeholds, int male, int female,
                                    int u18, int a18, int person, int k20_p_head) throws SQLException{
        System.out.println("prov: " + provinceCode + ", dis: " + districtCode + ", llg: " + llgCode + ", ward: " + wardCode
                + ", census: " + censusCode + ", name: " + censusName);
        statement.execute("INSERT INTO " + TABLE_CENSUS_UNIT +
                " (" + COLUMN_PROVINCE + ", " +
                COLUMN_DISTRICT + ", " +
                COLUMN_LLG + ", " +
                COLUMN_WARD + ", " +
                COLUMN_CENSUS_UNIT + ", " +
                COLUMN_NAME + ", " +
                COLUMN_HOUSEHOLDS + ", " +
                COLUMN_MALE + ", " +
                COLUMN_FEMALE + ", " +
                COLUMN_U18 + ", " +
                COLUMN_18A + ", " +
                COLUMN_PERSON + ", " +
                COLUMN_K20_p_HEAD +
                ") VALUES (\"" + provinceCode + "\", \"" + districtCode + "\", \"" + llgCode + "\", \"" + wardCode + "\", \"" + censusCode + "\", \"" +
                censusName + "\", " + houeholds + ", " + male + ", " + female + ", " + u18 + ", " + a18 + ", " + person + ", " + k20_p_head + ")");
    }

    private void instantiateTables(Statement statement) throws SQLException {
        instantiaeTableRegions(statement);

        statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_PROVINCE +
                " (" + COLUMN_PROVINCE + " TEXT, " + COLUMN_NAME + " TEXT)");

        statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_DISTRICT +
                " (" + COLUMN_PROVINCE + " TEXT, " + COLUMN_DISTRICT + " TEXT, " + COLUMN_NAME + " TEXT)");

        statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_LLG +
                " (" + COLUMN_PROVINCE + " TEXT, " + COLUMN_DISTRICT + " TEXT, " + COLUMN_LLG + " TEXT, "
                + COLUMN_NAME + " TEXT)");

        statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_WARD +
                " (" + COLUMN_PROVINCE + " TEXT, " + COLUMN_DISTRICT + " TEXT, " + COLUMN_LLG + " TEXT, "
                + COLUMN_WARD + " TEXT, " + COLUMN_NAME + " TEXT)");

        statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_CENSUS_UNIT +
                " (" + COLUMN_PROVINCE + " TEXT, " + COLUMN_DISTRICT + " TEXT, " + COLUMN_LLG + " TEXT, "
                + COLUMN_WARD + " TEXT, "+ COLUMN_CENSUS_UNIT + " TEXT, " + COLUMN_NAME + " TEXT, " +
                COLUMN_HOUSEHOLDS + " INTEGER, " + COLUMN_MALE + " INTEGER, " + COLUMN_FEMALE + " INTEGER, "
                + COLUMN_U18 + " INTEGER, " + COLUMN_18A + " INTEGER, " + COLUMN_PERSON + " INTEGER, "+
                COLUMN_K20_p_HEAD + " INTEGER)");
    }

    private void instantiaeTableRegions(Statement statement) throws SQLException{
        statement.execute("DROP TABLE IF EXISTS " + TABLE_REGIONS);

        statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_REGIONS +
                " (" + COLUMN_REGION + " TEXT, " + COLUMN_PROVINCE + " TEXT)");

        insertIntoRegions(statement, "Highlands", "07");
        insertIntoRegions(statement, "Highlands", "08");
        insertIntoRegions(statement, "Highlands", "09");
        insertIntoRegions(statement, "Highlands", "10");
        insertIntoRegions(statement, "Highlands", "11");
        insertIntoRegions(statement, "Highlands", "21");
        insertIntoRegions(statement, "Highlands", "22");
        insertIntoRegions(statement, "Islands", "16");
        insertIntoRegions(statement, "Islands", "17");
        insertIntoRegions(statement, "Islands", "18");
        insertIntoRegions(statement, "Islands", "19");
        insertIntoRegions(statement, "Islands", "20");
        insertIntoRegions(statement, "Momase", "12");
        insertIntoRegions(statement, "Momase", "13");
        insertIntoRegions(statement, "Momase", "14");
        insertIntoRegions(statement, "Momase", "15");
        insertIntoRegions(statement, "Southern", "01");
        insertIntoRegions(statement, "Southern", "02");
        insertIntoRegions(statement, "Southern", "03");
        insertIntoRegions(statement, "Southern", "04");
        insertIntoRegions(statement, "Southern", "05");
        insertIntoRegions(statement, "Southern", "06");
    }

    private void insertIntoRegions(Statement statement, String region, String province) throws SQLException {
        statement.execute("INSERT INTO " + TABLE_REGIONS +
                " (" + COLUMN_REGION + ", " +
                COLUMN_PROVINCE +
                ") VALUES (\"" + region + "\", " + province + ")");
    }

}