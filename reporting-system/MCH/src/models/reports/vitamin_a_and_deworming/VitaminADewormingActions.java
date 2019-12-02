package models.reports.vitamin_a_and_deworming;

import static database.SurveyDatasource.*;

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
<<<<<<< HEAD
import java.util.logging.Logger;


public class VitaminADewormingActions extends SurveyDatasource implements Actions {
    protected Logger logger;
=======


public class VitaminADewormingActions extends SurveyDatasource implements Actions {
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
    BaseReport report;
    ArrayList<Action> actions;

    public VitaminADewormingActions(BaseReport report) throws Exception{
<<<<<<< HEAD
        this.logger = Logger.getLogger(this.getClass().getName());
=======
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
        return "Supplies needed for action";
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

        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

<<<<<<< HEAD
        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);
=======
        System.out.println("VitaminADewormingNeeds.fetchActions.geoCodeFilter: " + geoCodeFilter);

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
                //ToDo: issue: manage handling exceptions
=======
                //ToDo: How to treat this scenario?
                System.err.println("VitaminADewormingNeeds.fetchActions: Wrong result set");
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
                throw new SQLException();
            }
            return needs;
        } catch (SQLException exception) {
            System.err.println(exception.getMessage());
            throw exception;
        }

    }

    private ArrayList<Action> generateActions() throws Exception{
        ArrayList<String> data = fetchActions();
        ArrayList<Action> actions = new ArrayList<>();
        actions.add(new Action("Vitamin A 100.0 IU", data.get(0), "doses"));
        actions.add(new Action("Vitamin A 200.0 IU", data.get(1), "doses"));
        actions.add(new Action("Albendazol tablets 400 mg", data.get(2), "tablets"));
        return actions;
    }
}
