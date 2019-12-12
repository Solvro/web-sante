package models.reports.newborn_care_breastfeeding_and_kmc;

import static database.SurveyDatasource.*;

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class NewbornCareBreastfeedingAndKmcActions extends SurveyDatasource implements Actions {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Action> actions;

    public NewbornCareBreastfeedingAndKmcActions(BaseReport report) throws Exception{
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
        return "Children needed breastfeeding consultation and kangaroo care: ";
    }

    @Override
    public String getComment() {
        return null;
    }

    @Override
    public String getTarget() {
        return null;
    }

    @Override
    public ArrayList<Action> getActions() {
        return actions;
    }

    private ArrayList<String> fetchActions() throws Exception{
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
        actions.add(new Action("Newborns who need breastfeeding consultation to ensure exclusive breastfeeding: ", data.get(0)));
        actions.add(new Action("Newborns with small weight who need to receiving urgently kangaroo mother care: ", data.get(1)));
        return actions;
    }
}
