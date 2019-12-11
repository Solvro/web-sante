<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
package models.reports.vitamin_a_and_deworming;

import static database.SurveyDatasource.*;
=======
package models.reports.newbon_care_postnatal_care_and_care_seeking;
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Actions.java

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
public class NewbornCarePCAndCS_Actions extends SurveyDatasource implements Actions {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Action> actions;

    public NewbornCarePCAndCS_Actions(BaseReport report) throws Exception{
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Actions.java
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
        return "Supplies needed for action";
=======
        return "Children who need postnatal care and consultation/treatment";
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Actions.java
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

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
=======
        String query = "SELECT SUM(" + COLUMN_ENC010 + "), " +
                "SUM(" + COLUMN_ENC014 + "), " +
                "SUM(" + COLUMN_ENC015 + ") " +
                "FROM " + TABLE_ANSWERS +
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Actions.java
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingActions.java
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
=======
                needs.add(Integer.toString(results.getInt(1)));
                needs.add(Integer.toString(results.getInt(2)));
                needs.add(Integer.toString(results.getInt(3)));
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Actions.java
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
        actions.add(new Action("Newborns who need postnatal visits:", data.get(0)));
        actions.add(new Action("Newborns who were sick:", data.get(1)));
        actions.add(new Action("Sick newborns who needs doctor's consultation:", data.get(2)));
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Actions.java
        return actions;
    }
}
