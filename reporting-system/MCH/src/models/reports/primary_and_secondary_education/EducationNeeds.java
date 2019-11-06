package models.reports.primary_and_secondary_education;

import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EducationNeeds extends SurveyDatasource implements Needs {
    BaseReport report;
    ArrayList<Need> needs;

    public EducationNeeds(BaseReport report) throws SQLException {
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
        return null;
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

        String query = "SELECT SUM(" + COLUMN_EEE201 + "), SUM(" + COLUMN_EEE204 + ")" +
                " FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\"" +
                " AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() + "\"" +
                " AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\";";

        System.out.println("EducationNeeds.fetchNeeds.geoCodeFilter: " + geoCodeFilter);

        System.out.println("Query: " + query);
        System.out.println("query1: " + "SELECT SUM(" + COLUMN_EEE201 + "), SUM(" + COLUMN_EEE204 + "), FROM " +
                TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" AND " + COLUMN_IDD001 +
                " LIKE \"" + report.getHeader().getMonth().getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                geoCodeFilter + "\"");

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
            } else {
                //ToDo: How to treat this scenario?
                System.err.println("Education.fetchNeeds: Wrong result set");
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
        needs.add(new Need("Number of children 6-15 years who are NOT ATTENDING primary school: ",
                data.get(0), "TARGET: 0"));
        needs.add(new Need("Number of children older than 15 years who are NOT ATTENDING secondary school: ",
                data.get(1), "TARGET: 0 - if possible"));
        return needs;
    }
}

