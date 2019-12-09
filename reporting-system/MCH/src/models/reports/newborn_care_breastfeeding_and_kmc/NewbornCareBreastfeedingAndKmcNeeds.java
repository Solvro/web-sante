package models.reports.newborn_care_breastfeeding_and_kmc;

import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class NewbornCareBreastfeedingAndKmcNeeds extends SurveyDatasource implements Needs {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Need> needs;

    public NewbornCareBreastfeedingAndKmcNeeds(BaseReport report) throws SQLException {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
        return null;
    }

    @Override
    public String getGeneralTarget() {
        return null;
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws SQLException{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_ENC008 + "), " +
                "SUM(" + COLUMN_ENC009 + ") " +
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
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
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

    private ArrayList<Need> generateNeeds() throws SQLException{
        ArrayList<String> data = fetchNeeds();
        ArrayList<Need> needs = new ArrayList<>();
        needs.add(new Need("No. of newborns who are getting other food than breastmilk: ",
                data.get(0), "TARGET A: 0"));
        needs.add(new Need("No. of newborns with very small weight not receiving KMC: ",
                data.get(1), "TARGET B: 0"));
        return needs;
    }
}
