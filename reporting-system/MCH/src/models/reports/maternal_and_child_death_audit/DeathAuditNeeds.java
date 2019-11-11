package models.reports.maternal_and_child_death_audit;

import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class DeathAuditNeeds extends SurveyDatasource implements Needs {
    BaseReport report;
    ArrayList<Need> needs;

    public DeathAuditNeeds(BaseReport report) throws SQLException {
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

    private ArrayList<String> fetchNeeds() throws SQLException{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EDA191 + "), SUM(" + COLUMN_EDA192 +
                "), SUM(" + COLUMN_EDA194 + "), SUM(" + COLUMN_EDA196 +
                "), SUM(" + COLUMN_EDA198 + "), SUM(" + COLUMN_EDA194 + "+" + COLUMN_EDA196 + "+" + COLUMN_EDA198 +
                "), SUM(" + COLUMN_EDA192 + "+" + COLUMN_EDA194 + "+" + COLUMN_EDA196 + "+" + COLUMN_EDA198 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        System.out.println("VitaminADewormingNeeds.fetchNeeds.geoCodeFilter: " + geoCodeFilter);

        System.out.println("Query: " + query);
        System.out.println("query1: " + "SELECT SUM(" + COLUMN_EDA191 + "), SUM(" + COLUMN_EDA192 + "), SUM(" + COLUMN_EDA194 +
                "), SUM(" + COLUMN_EDA198 + "), SUM(" + COLUMN_EDA194 + "+"  + COLUMN_EDA196 + "+"  + COLUMN_EDA198 +
                "), SUM(" + COLUMN_EDA192 + COLUMN_EDA194 + "+" + COLUMN_EDA196 + "+" + COLUMN_EDA198 +
                ") FROM " + TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" AND " + COLUMN_IDD001 +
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
                needs.add(Double.toString(results.getInt(5)));
                needs.add(Double.toString(results.getInt(6)));
                needs.add(Double.toString(results.getInt(7)));
            } else {
                //ToDo: How to treat this scenario?
                System.err.println("DeathAuditNeeds.fetchNeeds: Wrong result set");
                throw new SQLException();
            }
            return needs;
        } catch (SQLException exception) {
            System.err.println(exception.getMessage());
            throw exception;
        }
    }

    private ArrayList<Need> generateNeeds() throws SQLException{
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

