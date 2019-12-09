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

    public static ArrayList<Province> queryProvincesByRegion(String region) throws SQLException{
        String query = "SELECT " + COLUMN_PROVINCE + ", " + COLUMN_NAME + " FROM " +
                TABLE_PROVINCE + " WHERE " + COLUMN_PROVINCE + " IN " +
                " (SELECT " + COLUMN_PROVINCE + " FROM " + TABLE_REGIONS + " WHERE " + COLUMN_REGION + " LIKE \"" +
                region +"\")";

        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            resultSet = statement.executeQuery(query);
            ArrayList<Province> provinces = new ArrayList<>();
            while (resultSet.next()) {
                provinces.add(new Province(resultSet.getString(COLUMN_NAME), resultSet.getString(COLUMN_PROVINCE)));
            }
            return provinces;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            handleQueryElements(statement, resultSet);
        }
    }

    public static ArrayList<District> queryDistrict(Province province) throws Exception{
        String query = "SELECT " + COLUMN_DISTRICT + ", " + COLUMN_NAME + "," +
                COLUMN_PROVINCE + " FROM " + TABLE_DISTRICT + " WHERE " + COLUMN_PROVINCE + " LIKE \"" + province.getId() + "\"";

        Statement statement = null;
        ResultSet results = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            results = statement.executeQuery(query);
            ArrayList<District> districts = new ArrayList<>();
            while (results.next()) {
                districts.add(new District(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT)));
            }
            return districts;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            handleQueryElements(statement, results);
        }
    }

    public static ArrayList<LLG> queryLLG(District district) throws Exception {
        String query = "SELECT " + COLUMN_LLG + ", " + COLUMN_PROVINCE + ", " + COLUMN_DISTRICT + ", " + COLUMN_NAME + " FROM " +
                TABLE_LLG + " WHERE " + COLUMN_DISTRICT + " LIKE \"" + district.getDistrictCode() + "\" AND " + COLUMN_PROVINCE +
                " LIKE \"" + district.getProvinceCode() + "\"";

        Statement statement = null;
        ResultSet results = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            results = statement.executeQuery(query);
            ArrayList<LLG> llgs = new ArrayList<>();
            while (results.next()) {
                llgs.add(new LLG(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT), results.getString(COLUMN_LLG)));
            }
            return llgs;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            handleQueryElements(statement, results);
        }
    }

    public static ArrayList<Ward> queryWard(LLG llg) throws Exception {
        String query = "SELECT * FROM " + TABLE_WARD + " WHERE " + COLUMN_LLG + " LIKE \"" + llg.getLlgCode() + "\" AND " +
                COLUMN_DISTRICT + " LIKE \"" + llg.getDistrictCode() + "\" AND " + COLUMN_PROVINCE + " LIKE \"" + llg.getProvinceCode() + "\"";

        Statement statement = null;
        ResultSet results = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            results = statement.executeQuery(query);
            ArrayList<Ward> wards = new ArrayList<>();
            while (results.next()) {
                wards.add(new Ward(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT), results.getString(COLUMN_LLG), results.getString(COLUMN_WARD)));
            }
            return wards;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            handleQueryElements(statement, results);
        }
    }

    public static ArrayList<CensusUnit> queryCensusUnit(Ward ward) throws Exception {
        String query = "SELECT " + COLUMN_NAME + ", " + COLUMN_PROVINCE + ", " + COLUMN_DISTRICT + ", " + COLUMN_LLG + ", " +
                    COLUMN_WARD + ", " + COLUMN_CENSUS_UNIT +
                " FROM " + TABLE_CENSUS_UNIT +
                " WHERE " + COLUMN_WARD + " LIKE \"" + ward.getWardCode()  +
                "\" AND " + COLUMN_LLG + " LIKE \"" + ward.getLlgCode() +
                "\" AND " + COLUMN_DISTRICT + " LIKE \"" + ward.getDistrictCode() +
                "\" AND " + COLUMN_PROVINCE + " LIKE \"" + ward.getProvinceCode() + "\"";

        Statement statement = null;
        ResultSet results = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            results = statement.executeQuery(query);
            ArrayList<CensusUnit> units = new ArrayList<>();
            while (results.next()) {
                units.add(new CensusUnit(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT), results.getString(COLUMN_LLG), results.getString(COLUMN_WARD),
                        results.getString(COLUMN_CENSUS_UNIT)));
            }
            return units;
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            handleQueryElements(statement, results);
        }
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
