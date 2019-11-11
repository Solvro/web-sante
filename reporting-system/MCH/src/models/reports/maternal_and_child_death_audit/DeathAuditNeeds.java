package models.reports.maternal_and_child_death_audit;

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

public class DeathAuditNeeds extends SurveyDatasource implements Needs {
    protected Logger logger;
    BaseReport report;
    ArrayList<Need> needs;

    public DeathAuditNeeds(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
        return "Deaths since january";
    }

    @Override
    public String getGeneralTarget() {
        return null;
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws Exception{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EDA191 + "), " +
                "SUM(" + COLUMN_EDA192 + "), " +
                "SUM(" + COLUMN_EDA194 + "), " +
                "SUM(" + COLUMN_EDA196 + "), " +
                "SUM(" + COLUMN_EDA198 + "), " +
                "SUM(" + COLUMN_EDA194 + "+" + COLUMN_EDA196 + "+" + COLUMN_EDA198 + "), " +
                "SUM(" + COLUMN_EDA192 + "+" + COLUMN_EDA194 + "+" + COLUMN_EDA196 + "+" + COLUMN_EDA198 + ") " +
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: " + query);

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
                needs.add(Integer.toString(results.getInt(6)));
                needs.add(Integer.toString(results.getInt(7)));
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
        needs.add(new Need("All deaths: ",
                data.get(0)));
        needs.add(new Need("Maternal death: ",
                data.get(1)));
        needs.add(new Need("Newborn death: ",
                data.get(2)));
        needs.add(new Need("Infant death: ",
                data.get(3)));
        needs.add(new Need("Death of child 1-14 years old: ",
                data.get(4)));
        needs.add(new Need("All deaths of child 0-14 years: ",
                data.get(5)));
        needs.add(new Need("All maternal and child deaths: ",
                data.get(6)));
        return needs;
    }
}

