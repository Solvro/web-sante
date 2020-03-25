package models.reports.polio_immunizations;

import database.SurveyDatasource;
import javafx.util.Pair;
import models.interfaces.Related;
import models.objects.report_elements.SummaryList;
import models.reports.BaseReport;
import models.reports.ReportType;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.IntStream;

public class PolioImmunizationsRelated extends SurveyDatasource implements Related {

    private Logger logger;
    private BaseReport report;
    private ArrayList<SummaryList> relatedList;

    PolioImmunizationsRelated(BaseReport report) throws SQLException {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.relatedList = generateLists();
    }

    @Override
    public ArrayList<SummaryList> getRelatedLists() {
        return this.relatedList;
    }

    @Override
    public ArrayList<ReportType> getRelatedReports() {
        return new ArrayList<>();
    }

    private ArrayList<String[]>[] fetchData() throws SQLException {
        ArrayList<String[]>[] data = new ArrayList[3];

        IntStream.range(0, data.length)
              .forEach(index -> data[index] = new ArrayList<>());

        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        int clusterGeocodeIndex = 1;
        int householdCodeIndex = 2;

        String query = "SELECT " + COLUMN_IDD002 + ", " +
                COLUMN_IDD003 + ", " +
                COLUMN_ECC018 + ", " +  //Children who misses 1st dose of OPV
                COLUMN_ECC022 + ", " +  //Children who misses 2nd dose of OPV
                COLUMN_ECC028 + ", " +  //Children who misses 3rd dose of OPV
                COLUMN_ECC029 +         //Children who misses dose of IPV
                " FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" " +
                "AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() + "\" " +
                "AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\" " +
                "AND (" + COLUMN_ECC018 + " > 0 OR " + COLUMN_ECC022 + " > 0 OR " + COLUMN_ECC028 + " > 0)";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        Statement statement = null;
        ResultSet results = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            results = statement.executeQuery(query);
            while (results.next()) {
                ArrayList<Integer> doseDeficit = new ArrayList<>();

                doseDeficit.add(results.getInt(3));        // Index of first dose OPV deficit result value
                doseDeficit.add(results.getInt(4));        // Index of second dose OPV deficit result value
                // Index of third dose OPV and IPV dose deficit result value together
                doseDeficit.add(results.getInt(5) + results.getInt(6));

                for (int resultIndex = 0; resultIndex < doseDeficit.size(); resultIndex++) {
                    if (doseDeficit.get(resultIndex) > 0) {
                            data[resultIndex].add(
                                  new String[]{
                                        results.getString(clusterGeocodeIndex),
                                        results.getString(householdCodeIndex),
                                        Integer.toString(doseDeficit.get(resultIndex))
                                  });
                    }
                }
            }
            return data;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        } finally {
            handleQueryElements(statement, results);
        }
    }

    private ArrayList<SummaryList> generateLists() throws SQLException {
        final String listTitlePattern = "Children who need %s dose of OPV";
        final String listDescriptionPattern = "Polio immunizations list %s description.";

        ArrayList<String[]>[] data = fetchData();
        ArrayList<SummaryList> relatedList = new ArrayList<>();

        String[] columns = new String[]{"Geocode", "Household ID", "Nr of. children"};
        Deque<String> titles = generateDeque(new String[]{"1st", "2nd", "3rd" }, listTitlePattern);
        Deque<String> descriptions = generateDeque(new String[]{"one", "two", "three" }, listDescriptionPattern);

        for(ArrayList<String[]> dataRow: data) {
            dataRow.add(0, columns);
            relatedList.add(
                  makeList(
                        dataRow,
                        titles.pop(),
                        descriptions.pop()
                  )
            );
        }
        return relatedList;
    }

    private Deque<String> generateDeque(String[] labels, String text) {
        Deque<String> deque = new ArrayDeque<>();
        for(String order : labels) {
            deque.add(String.format(text, order));
        }
        return deque;
    }

    private SummaryList makeList(ArrayList<String[]> data, String title, String description) {
        logger.info("List: " + title + " size: " + data.size());

        return new SummaryList(
                report.getHeader(),
                title,
                data.toArray(new String[data.size()][3]),
                description
        );
    }
}
