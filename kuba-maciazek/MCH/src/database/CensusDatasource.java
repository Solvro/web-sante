package database;

import database.AdministrationLevelModels.*;
import models.Pair;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CensusDatasource {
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

    public static ArrayList<Region> queryRegions() {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT DISTINCT " + COLUMN_REGION + " FROM " +
                     TABLE_REGIONS + " ORDER BY " + COLUMN_REGION + " DESC")) {
            ArrayList<Region> regions = new ArrayList<>();
            while (results.next()) {
                regions.add(new Region(results.getString(COLUMN_REGION)));
            }
            return regions;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static ArrayList<Province> queryProvincesByRegion(String region) throws SQLException{
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT " + COLUMN_PROVINCE + ", " + COLUMN_NAME + " FROM " +
                     TABLE_PROVINCE + " WHERE " + COLUMN_PROVINCE + " IN " +
                     " (SELECT " + COLUMN_PROVINCE + " FROM " + TABLE_REGIONS + " WHERE " + COLUMN_REGION + " LIKE \"" +
                     region +"\")")) {
            ArrayList<Province> provinces = new ArrayList<>();
            while (results.next()) {
                provinces.add(new Province(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE)));
            }
            return provinces;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static ArrayList<District> queryDistrict(String provCode) throws SQLException{
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT " + COLUMN_DISTRICT + ", " + COLUMN_NAME + "," +
                     COLUMN_PROVINCE + " FROM " + TABLE_DISTRICT + " WHERE " + COLUMN_PROVINCE + " LIKE \"" + provCode + "\"")) {
            ArrayList<District> districts = new ArrayList<>();
            while (results.next()) {
                districts.add(new District(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT)));
            }
            return districts;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static ArrayList<LLG> queryLLG(String provCode, String disCode) throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT " + COLUMN_LLG + ", " + COLUMN_PROVINCE + ", " + COLUMN_DISTRICT + ", " + COLUMN_NAME + " FROM " +
                     TABLE_LLG + " WHERE " + COLUMN_DISTRICT + " LIKE \"" + disCode + "\" AND " + COLUMN_PROVINCE + " LIKE \"" + provCode + "\"")) {
            ArrayList<LLG> llgs = new ArrayList<>();
            while (results.next()) {
                llgs.add(new LLG(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT), results.getString(COLUMN_LLG)));
            }
            return llgs;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static ArrayList<Ward> queryWard(String provCode, String disCode, String llgCode) throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT * FROM " +
                     TABLE_WARD + " WHERE " + COLUMN_LLG + " LIKE \"" + llgCode + "\" AND " + COLUMN_DISTRICT + " LIKE \"" +
                     disCode + "\" AND " + COLUMN_PROVINCE + " LIKE \"" + provCode + "\"")) {
            ArrayList<Ward> wards = new ArrayList<>();
            while (results.next()) {
                wards.add(new Ward(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT), results.getString(COLUMN_LLG), results.getString(COLUMN_WARD)));
            }
            return wards;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static ArrayList<CensusUnit> queryCensusUnit(String provCode, String disCode, String llgCode, String wardCode)
            throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT " + COLUMN_NAME + ", " + COLUMN_PROVINCE + ", " +
                     COLUMN_DISTRICT + ", " + COLUMN_LLG + ", " + COLUMN_WARD + ", " + COLUMN_CENSUS_UNIT +" FROM " +
                     TABLE_CENSUS_UNIT + " WHERE " + COLUMN_WARD + " LIKE \"" + wardCode  + "\" AND " + COLUMN_LLG +
                     " LIKE \"" + llgCode + "\" AND " + COLUMN_DISTRICT + " LIKE \"" + disCode + "\" AND " +
                     COLUMN_PROVINCE + " LIKE \"" + provCode + "\"")) {
            ArrayList<CensusUnit> units = new ArrayList<>();
            while (results.next()) {
                units.add(new CensusUnit(results.getString(COLUMN_NAME), results.getString(COLUMN_PROVINCE),
                        results.getString(COLUMN_DISTRICT), results.getString(COLUMN_LLG), results.getString(COLUMN_WARD),
                        results.getString(COLUMN_CENSUS_UNIT)));
            }
            return units;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    /*public static List<Pair> queryDistrictByProvince(String provCode) throws SQLException{
        return queryArea(TABLE_DISTRICT, COLUMN_DISTRICT, COLUMN_PROVINCE, provCode);
    }

    public static List<Pair> queryLLGByDistrict(String disCode) throws SQLException {
        return queryArea(TABLE_LLG, COLUMN_LLG, COLUMN_DISTRICT, disCode);
    }

    public static List<Pair> queryWardByLLG(String llgCode) throws SQLException {
        return queryArea(TABLE_WARD, COLUMN_WARD, COLUMN_LLG, llgCode);
    }

    public static List<Pair> queryCensusUnitByWard(String wardCode) throws SQLException {
        return queryArea(TABLE_CENSUS_UNIT, COLUMN_CENSUS_UNIT, COLUMN_WARD, wardCode);
    }

    private static List<Pair> queryArea(String dataSource, String queriedLevel, String filterLevel, String filterCode) throws SQLException {
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT " + queriedLevel + ", " + COLUMN_NAME + " FROM " +
                     dataSource + " WHERE " + filterLevel + " LIKE " + filterCode)) {
            List<Pair> list = new ArrayList<>();
            while (results.next()) {
                list.add(new Pair(results.getString(queriedLevel), results.getString(COLUMN_NAME)));
            }
            return list;
        } catch (SQLException exception) {
            throw exception;
        }
    }*/
}


