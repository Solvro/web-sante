package models.reports.tetanus_toxoid_for_non_pregnant;

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class TetanusToxoidActions extends SurveyDatasource implements Actions {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Action> actions;

    public TetanusToxoidActions(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
        return "Doses of tetanus toxoid (TT) needed:";
    }

    @Override
    public String getComment() {
        return "In single session use no more doses than needed for 5th round";
    }

    @Override
    public String getTarget() {
        return null;
    }

    @Override
    public ArrayList<Action> getActions() {
        return actions;
    }

    private ArrayList<String> fetchActions() throws Exception {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EAD152 + "), " +
                "SUM(" + COLUMN_EAD153 + "), " +
                "SUM(" + COLUMN_EAD154 + "), " +
                "SUM(" + COLUMN_EAD155 + "), " +
                "SUM(" + COLUMN_EAD156 + "), " +
                "SUM(" + COLUMN_EAD152 + " + " + COLUMN_EAD153 + " + " + COLUMN_EAD154 + " + " +
                         COLUMN_EAD155 + " + " + COLUMN_EAD156 + ") " +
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
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
                needs.add(Double.toString(results.getInt(4)));
                needs.add(Double.toString(results.getInt(5)));
                needs.add(Double.toString(results.getInt(6)));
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

    private ArrayList<Action> generateActions() throws Exception{
        ArrayList<String> data = fetchActions();
        ArrayList<Action> actions = new ArrayList<>();
        actions.add(new Action("For 1st dose of TT", data.get(0)));
        actions.add(new Action("For 2nd dose of TT", data.get(1)));
        actions.add(new Action("For 3rd dose of TT", data.get(2)));
        actions.add(new Action("For 4th dose of TT", data.get(3)));
        actions.add(new Action("For 5th dose of TT", data.get(4)));
        actions.add(new Action("Total TT needed", data.get(5)));
        return actions;
    }
}

