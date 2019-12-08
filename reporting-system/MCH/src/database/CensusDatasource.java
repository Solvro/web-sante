package database;

import models.objects.administration.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class CensusDatasource extends Datasource {
    private static final String SCHEMA_CENSUS_UNIT_DATA = "census_unit_data";

    private static final String TABLE_REGIONS = SCHEMA_CENSUS_UNIT_DATA + "." + "Regions";
    private static final String TABLE_PROVINCE = SCHEMA_CENSUS_UNIT_DATA + "." + "Provinces";
    private static final String TABLE_DISTRICT = SCHEMA_CENSUS_UNIT_DATA + "." + "Districts";
    private static final String TABLE_LLG = SCHEMA_CENSUS_UNIT_DATA + "." + "LLGs";
    private static final String TABLE_WARD = SCHEMA_CENSUS_UNIT_DATA + "." + "Wards";
    private static final String TABLE_CENSUS_UNIT = SCHEMA_CENSUS_UNIT_DATA + "." + "Census_Units";

    private static final String COLUMN_NAME = "Name";
    private static final String COLUMN_REGION = "Region";
    private static final String COLUMN_PROVINCE = "Province";
    private static final String COLUMN_DISTRICT = "District";
    private static final String COLUMN_LLG = "LLG";
    private static final String COLUMN_WARD = "Ward";
    private static final String COLUMN_CENSUS_UNIT = "Census_Unit";
    private static final String COLUMN_HOUSEHOLDS = "Household";
    private static final String COLUMN_MALE = "Males";
    private static final String COLUMN_FEMALE = "Females";
    private static final String COLUMN_U18 = "U18";
    private static final String COLUMN_18A = "18A";
    private static final String COLUMN_PERSON = "Person";
    private static final String COLUMN_K20_p_HEAD = "K20_p_Head";

    public static ArrayList<Region> queryRegions() throws Exception{
        String query = "SELECT DISTINCT " + COLUMN_REGION + " FROM " +
                TABLE_REGIONS + " ORDER BY " + COLUMN_REGION + " DESC";

        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            resultSet = statement.executeQuery(query);
            ArrayList<Region> regions = new ArrayList<>();
            while (resultSet.next()) {
                regions.add(new Region(resultSet.getString(COLUMN_REGION)));
            }
            return regions;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            handleQueryElements(statement, resultSet);
        }
    }

    //ToDo: implement queryProvinces
    public static ArrayList<Province> queryProvincesByRegion() throws SQLException{
        return null;
    }

    //ToDo: implement queryDistricts
    public static ArrayList<District> queryDistrict() throws SQLException{
        return null;
    }

    //ToDo: implement queryLLGs
    public static ArrayList<LLG> queryLLG() throws SQLException {
        return null;
    }

    //ToDo: implement queryWards
    public static ArrayList<Ward> queryWard() throws SQLException {
        return null;
    }

    //ToDo: implement queryCensusUnits
    public static ArrayList<CensusUnit> queryCensusUnit() throws SQLException {
        return null;
    }

    //ToDo: convert repetition in CensusDatasource and SurveyDatasource to one quert in Datasource class
    protected static void handleQueryElements(Statement statement, ResultSet resultSet) {
        try {
            if (statement != null) {
                statement.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();    //Should I throw it?
        }
        try {
            if (resultSet != null) {
                resultSet.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();    //Should I throw it?
        }
    }
}
