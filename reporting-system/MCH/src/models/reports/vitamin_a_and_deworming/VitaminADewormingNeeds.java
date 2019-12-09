package models.reports.vitamin_a_and_deworming;

import database.Datasource;
import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
<<<<<<< HEAD
import java.util.logging.Logger;

public class VitaminADewormingNeeds extends SurveyDatasource implements Needs {
    protected Logger logger;
=======

public class VitaminADewormingNeeds extends SurveyDatasource implements Needs {
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
    BaseReport report;
    ArrayList<Need> needs;

    public VitaminADewormingNeeds(BaseReport report) throws SQLException{
<<<<<<< HEAD
        this.logger = Logger.getLogger(this.getClass().getName());
=======
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
        return null;
    }

    @Override
    public String getGeneralTarget() {
        return "0";
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws SQLException {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

<<<<<<< HEAD
        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);
=======
        System.out.println("VitaminADewormingNeeds.fetchNeeds.geoCodeFilter: " + geoCodeFilter);

        System.out.println("Query: " + query);
        System.out.println("query1: " + "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +") FROM " +
                TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" AND " + COLUMN_IDD001 +
                " LIKE \"" + report.getHeader().getMonth().getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                geoCodeFilter + "\"");
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
            } else {
<<<<<<< HEAD
                //ToDo: Issue: handling exceptions
=======
                //ToDo: How to treat this scenario?
                System.err.println("VitaminADewormingNeeds.fetchNeeds: Wrong result set");
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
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
        needs.add(new Need("No. of children 6-12 month who need Vitamin A: ",
                data.get(0), "TARGET B: 0"));
        needs.add(new Need("No. of children 1-5 years old who need Vitamin A: ",
                data.get(1), "TARGET B: 0"));
        needs.add(new Need("No. of children 1-5 years old who need Albendazohl: ",
                data.get(2), "TARGET B: 0"));
        needs.add(new Need("Total no. of children who need Albendazohl or/and Vitamin A: ",
                "unknown source", "TARGET B: 0"));
        return needs;
    }
}
