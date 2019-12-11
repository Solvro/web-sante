package models.reports.tetanus_toxoid_for_non_pregnant;

import database.Datasource;
import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;
import models.reports.InvalidResultSetException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class TetanusToxoidNeeds extends SurveyDatasource implements Needs {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Need> needs;

    public TetanusToxoidNeeds(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
        return "Number of females 15-45 old missing:";
    }

    @Override
    public String getGeneralTarget() {
        return "0";
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws Exception{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EAD152 + "), " +
                "SUM(" + COLUMN_EAD153 + "), " +
                "SUM(" + COLUMN_EAD154 + "), " +
                "SUM(" + COLUMN_EAD155 + "), " +
                "SUM(" + COLUMN_EAD156 + ") " +
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        Statement statement = null;
        ResultSet results = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            logger.info("Query timeout: "+ statement.getQueryTimeout());
            results = statement.executeQuery(query);
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
                needs.add(Integer.toString(results.getInt(1)));
                needs.add(Integer.toString(results.getInt(2)));
                needs.add(Integer.toString(results.getInt(3)));
                needs.add(Integer.toString(results.getInt(4)));
                needs.add(Integer.toString(results.getInt(5)));
            } else {
                throw new InvalidResultSetException(this.getClass().getName() +" : Wrong result set");
            }
            return needs;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        } finally {
            handleQueryElements(statement, results);
        }
    }

    private ArrayList<Need> generateNeeds() throws Exception{
        ArrayList<String> data = fetchNeeds();
        ArrayList<Need> needs = new ArrayList<>();
        needs.add(new Need("1st dose of tetanus toxoid: ",
                data.get(0)));
        needs.add(new Need("2nd dose of tetanus toxoid: ",
                data.get(1)));
        needs.add(new Need("3rd dose of tetanus toxoid: ",
                data.get(2)));
        needs.add(new Need("4th dose of tetanus toxoid: ",
                data.get(3)));
        needs.add(new Need("5th dose of tetanus toxoid: ",
                data.get(4)));
        return needs;
    }
}
