package models.reports.newbon_care_postnatal_care_and_care_seeking;

import database.Datasource;
import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;
import models.reports.vitamin_a_and_deworming.VitaminADewormingNeeds;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class NewbornCarePCAndCS_Needs extends SurveyDatasource implements Needs {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Need> needs;

    public NewbornCarePCAndCS_Needs(BaseReport report) throws SQLException {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
        return "Needs number of newborns";
    }

    @Override
    public String getGeneralTarget() {
        return null;
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws SQLException {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_ENC010  + "), " +
                "SUM(" + COLUMN_ENC011 + "), " +
                "SUM(" +  COLUMN_ENC015 + ") " +
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
                needs.add(Integer.toString(results.getInt(1)));
                needs.add(Integer.toString(results.getInt(2)));
                needs.add(Integer.toString(results.getInt(3)));
            } else {
                //ToDo: Issue: handling exceptions
                throw new SQLException();
            }
            return needs;
        } catch (SQLException exception) {
            System.err.println(exception.getMessage());
            throw exception;
        }
    }

    private ArrayList<Need> generateNeeds() throws SQLException {
        ArrayList<String> data = fetchNeeds();
        ArrayList<Need> needs = new ArrayList<>();
        needs.add(new Need("who weren't seen at least twice by health worker since born: ",
                data.get(0), "TARGET A: 0"));
        needs.add(new Need("who weren't seen by health worker during 7 days after birth: ",
                data.get(1), "TARGET A: 0"));
        needs.add(new Need("who were/are sick and weren't seen by heath worker: ",
                data.get(2), "TARGET B: 0"));
        return needs;
    }
}
