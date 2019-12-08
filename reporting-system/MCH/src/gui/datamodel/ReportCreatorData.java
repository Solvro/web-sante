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

}
