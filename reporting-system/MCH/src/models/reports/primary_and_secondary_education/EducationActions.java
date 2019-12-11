package models.reports.primary_and_secondary_education;

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class EducationActions extends SurveyDatasource implements Actions {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Action> actions;

    public EducationActions(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
        return "PROBLEMS";
    }

    @Override
    public String getComment() {
        return "Child labour, adolescent pregnancy";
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

        String query = "SELECT SUM(" + COLUMN_EEE202 + "), " +
                "SUM(" + COLUMN_EEE205 + "), " +
                "SUM(" + COLUMN_EEE206 + ") " +
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\"" +
                " AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() + "\"" +
                " AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\";";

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
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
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

    private ArrayList<Action> generateActions() throws Exception {
        ArrayList<String> data = fetchActions();
        ArrayList<Action> actions = new ArrayList<>();
        actions.add(new Action("Number of children who are not attending primary school because have to work: ", data.get(0)));
        actions.add(new Action("Number of adolescent who are not attending secondary school due to pregnancy: ", data.get(1)));
        actions.add(new Action("Number of adolescent who are not attending secondary school due to having own children: ", data.get(2)));
        return actions;
    }
}
