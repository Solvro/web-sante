package models.reports.maternal_and_child_death_audit;

import database.SurveyDatasource;
import models.interfaces.Actions;
import models.objects.report_elements.Action;
import models.reports.BaseReport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DeathAuditActions extends SurveyDatasource implements Actions {
    BaseReport report;
    ArrayList<Action> actions;

    public DeathAuditActions(BaseReport report) throws Exception{
        this.report = report;
        this.actions = generateActions();
    }

    @Override
    public String getTitle() {
        return "Death not audited";
    }

    @Override
    public String getComment() {
        return "Accumulative numbers since January";
    }

    @Override
    public String getTarget() {
        return "0";
    }

    @Override
    public ArrayList<Action> getActions() {
        return actions;
    }

    private ArrayList<String> fetchActions() throws Exception{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EDA193 + "), SUM(" + COLUMN_EDA195 + "), SUM(" + COLUMN_EDA197 +
                "), SUM(" + COLUMN_EDA199 + ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        System.out.println("DeathAuditNeeds.fetchActions.geoCodeFilter: " + geoCodeFilter);

        System.out.println("Query: " + query);
        System.out.println("query1: " + "SELECT SUM(" + COLUMN_EDA193 + "), SUM(" + COLUMN_EDA195 + "), SUM(" + COLUMN_EDA197 +
                "), SUM(" + COLUMN_EDA199 + ") FROM " +
                TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" AND " + COLUMN_IDD001 +
                " LIKE \"" + report.getHeader().getMonth().getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                geoCodeFilter + "\"");

        try (Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
                needs.add(Double.toString(results.getInt(4)));
            } else {
                //ToDo: How to treat this scenario?
                System.err.println("DeathAuditNeeds.fetchActions: Wrong result set");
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
        actions.add(new Action("Maternal deaths not audited", data.get(0)));
        actions.add(new Action("Neonatal deaths not audited", data.get(1)));
        actions.add(new Action("Infant deaths not audited", data.get(2)));
        actions.add(new Action("Death of child 1-14 years old not audited", data.get(3)));
        return actions;
    }
}
