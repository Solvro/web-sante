<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
package models.reports.vitamin_a_and_deworming;

import static database.SurveyDatasource.*;
=======
package models.reports.tetanus_toxoid_for_non_pregnant;
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java

public class VitaminADewormingActions extends SurveyDatasource implements Actions {
    protected Logger logger;
    BaseReport report;
    ArrayList<Action> actions;

    public VitaminADewormingActions(BaseReport report) throws Exception{
=======
public class TetanusToxoidActions extends SurveyDatasource implements Actions {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Action> actions;

    public TetanusToxoidActions(BaseReport report) throws Exception{
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
        return "Supplies needed for action";
=======
        return "Doses of tetanus toxoid (TT) needed:";
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java
    }

    @Override
    public String getComment() {
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
        return null;
=======
        return "In single session use no more doses than needed for 5th round";
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java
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

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
=======
        String query = "SELECT SUM(" + COLUMN_EAD152 + "), " +
                "SUM(" + COLUMN_EAD153 + "), " +
                "SUM(" + COLUMN_EAD154 + "), " +
                "SUM(" + COLUMN_EAD155 + "), " +
                "SUM(" + COLUMN_EAD156 + "), " +
                "SUM(" + COLUMN_EAD152 + " + " + COLUMN_EAD153 + " + " + COLUMN_EAD154 + " + " +
                         COLUMN_EAD155 + " + " + COLUMN_EAD156 + ") " +
                "FROM " + TABLE_ANSWERS +
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java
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
                needs.add(Double.toString(results.getInt(3)));
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
=======
                needs.add(Double.toString(results.getInt(4)));
                needs.add(Double.toString(results.getInt(5)));
                needs.add(Double.toString(results.getInt(6)));
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java
            } else {
                //ToDo: issue: manage handling exceptions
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
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
        actions.add(new Action("Vitamin A 100.0 IU", data.get(0), "doses"));
        actions.add(new Action("Vitamin A 200.0 IU", data.get(1), "doses"));
        actions.add(new Action("Albendazol tablets 400 mg", data.get(2), "tablets"));
=======
        actions.add(new Action("For 1st dose of TT", data.get(0)));
        actions.add(new Action("For 2nd dose of TT", data.get(1)));
        actions.add(new Action("For 3rd dose of TT", data.get(2)));
        actions.add(new Action("For 4th dose of TT", data.get(3)));
        actions.add(new Action("For 5th dose of TT", data.get(4)));
        actions.add(new Action("Total TT needed", data.get(5)));
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidActions.java
        return actions;
    }
}

