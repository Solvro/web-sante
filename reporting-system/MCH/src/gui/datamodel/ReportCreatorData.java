package gui.datamodel;

import database.CensusDatasource;
import database.DatabaseExceptionHandler;
import database.Datasource;
import database.reporting_period.*;
import models.objects.administration.*;
import models.reports.ReportType;

import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;

public class ReportCreatorData {
    public ArrayList<ReportType> categories;
    public ArrayList<Region> regions;
    public ArrayList<Province> provinces;
    public ArrayList<District> districts;
    public ArrayList<LLG> llgs;
    public ArrayList<Ward> wards;
    public ArrayList<CensusUnit> censusUnits;
    public ArrayList<Year> years;
    public ArrayList<Month> months;

    public ReportCreatorData() {
        this.categories = new ArrayList<>();
        this.regions = new ArrayList<>();
        this.provinces = new ArrayList<>();
        this.districts = new ArrayList<>();
        this.llgs = new ArrayList<>();
        this.wards = new ArrayList<>();
        this.censusUnits = new ArrayList<>();
        this.years = new ArrayList<>();
        this.months = new ArrayList<>();

        this.categories.addAll(Arrays.asList(ReportType.values()));
        this.years.addAll(Arrays.asList(Year.values()));
        this.months.addAll(Arrays.asList(Month.values()));
    }

    public void setRegions() throws Exception{
        int connErrors = Datasource.MAX_RECONNECTS;
        ArrayList<Region> regions = null;

        while (regions == null) {
            try {
                Datasource.openConnection();
                regions = CensusDatasource.queryRegions();
            } catch (Exception e) {
                connErrors = DatabaseExceptionHandler.handleException(connErrors, e);
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();    //Throw or not?
                }
            }
        }
        this.regions = regions;
    }

    public void setProvinces(String region) throws Exception{
        int connErrors = Datasource.MAX_RECONNECTS;
        ArrayList<Province> provinces = null;

        while (provinces == null) {
            try {
                Datasource.openConnection();
                provinces = CensusDatasource.queryProvincesByRegion(region);
//                provinces.add(0, new Province("All", "??"));
            } catch (Exception e) {
                connErrors = DatabaseExceptionHandler.handleException(connErrors, e);
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();    //Throw or not?
                }
            }
        }
        this.provinces = provinces;
    }

    public void setDistricts(Province province) throws Exception {
        int connErrors = Datasource.MAX_RECONNECTS;
        ArrayList<District> districts = null;

        while (districts == null) {
            try {
                Datasource.openConnection();
                districts = CensusDatasource.queryDistrict(province);
//                districts.add(0, new District("All", "??", "??"));
            } catch (Exception e) {
                connErrors = DatabaseExceptionHandler.handleException(connErrors, e);
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();    //Throw or not?
                }
            }
        }
        this.districts = districts;
    }

    public void setLLGs(District district) throws Exception {
        int connErrors = Datasource.MAX_RECONNECTS;
        ArrayList<LLG> llgs = null;

        while (llgs == null) {
            try {
                Datasource.openConnection();
                llgs = CensusDatasource.queryLLG(district);
//                llgs.add(0, new LLG("All", "??", "??", "??"));
            } catch (Exception e) {
                connErrors = DatabaseExceptionHandler.handleException(connErrors, e);
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();    //Throw or not?
                }
            }
        }
        this.llgs = llgs;
    }

    public void setWards(LLG llg) throws Exception {
        int connErrors = Datasource.MAX_RECONNECTS;
        ArrayList<Ward> wards = null;

        while (wards == null) {
            try {
                Datasource.openConnection();
                wards = CensusDatasource.queryWard(llg);
//                wards.add(0, new Ward("All", "??", "??", "??", "??"));
            } catch (Exception e) {
                connErrors = DatabaseExceptionHandler.handleException(connErrors, e);
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();    //Throw or not?
                }
            }
        }
        this.wards = wards;
    }

    public void setCensusUnits(Ward ward) throws Exception {
        int connErrors = Datasource.MAX_RECONNECTS;
        ArrayList<CensusUnit> censusUnits = null;

        while (censusUnits == null) {
            try {
                Datasource.openConnection();
                censusUnits = CensusDatasource.queryCensusUnit(ward);
//                censusUnits.add(0, new CensusUnit("All", "??", "??", "??",
//                        "??", "???"));
            } catch (Exception e) {
                connErrors = DatabaseExceptionHandler.handleException(connErrors, e);
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();    //Throw or not?
                }
            }
        }
        this.censusUnits = censusUnits;
    }

}
