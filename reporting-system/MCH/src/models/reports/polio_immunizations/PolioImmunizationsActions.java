package models.reports.polio_immunizations;

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.BaseReport;
import models.reports.InvalidResultSetException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class PolioImmunizationsActions extends SurveyDatasource implements Actions {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Action> actions;
    private int reportActionsCount = 4;
    private final String actionsTitle = "Action - doses of polio vaccine needed: ";

    PolioImmunizationsActions(BaseReport report) throws InvalidResultSetException, SQLException {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
        return actionsTitle;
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

    private ArrayList<Integer> fetchActions() throws InvalidResultSetException, SQLException {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_ECC020 + "), " + //Children not given 1st dose OPV
                "SUM(" + COLUMN_ECC024 + "), " +    //Children not given 2nd dose OPV
                "SUM(" + COLUMN_ECC028 + "), " +    //Children not given 3rd dose OPV
                "SUM(" + COLUMN_ECC029 + ") " +     //Children not given IPV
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
            results = statement.executeQuery(query);
            ArrayList<Integer> needs = new ArrayList<>();
            if (results.next()) {
                for(int resultIdx = 1; resultIdx <= reportActionsCount; resultIdx++) {
                    needs.add(results.getInt(resultIdx));
                }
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

    private ArrayList<Action> generateActions() throws InvalidResultSetException, SQLException {
        final String actionsTitlePattern = "OPV for children above %d month old";
        ArrayList<Integer> data = fetchActions();
        ArrayList<Action> actions = new ArrayList<>();
        int dosesInTotal = data.get(0) + data.get(1) + data.get(2);

        for(int month: new int[]{1, 2, 3}) {
            actions.add(
                    new Action(
                          String.format(actionsTitlePattern, month),
                          data.get(month - 1).toString(),
                          "doses"
                    )
            );
        }
        actions.add(new Action("Total number of OPV doses needed", Integer.toString(dosesInTotal)));
        actions.add(new Action("Number of IPV doses needed", data.get(3).toString()));

        return actions;
    }
}
