package models.reports.tetanus_toxoid_for_non_pregnant;

import database.SurveyDatasource;
import models.interfaces.Related;
import models.objects.report_elements.SummaryList;
import models.reports.BaseHeader;
import models.reports.BaseReport;
import models.reports.ReportType;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class TetanusToxoidRelated extends SurveyDatasource implements Related {
    private Logger logger;
    private BaseReport report;
    private ArrayList<SummaryList> lists;

    public TetanusToxoidRelated(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.lists = generateLists();
    }

    @Override
    public ArrayList<SummaryList> getRelatedLists() {
        return this.lists;
    }

    @Override
    public ArrayList<ReportType> getRelatedReports() {
        return new ArrayList<>();
    }

    private ArrayList<String[]>[] fetchData() throws Exception {
        ArrayList<String[]>[] data = new ArrayList[1];
        for (int i = 0; i < 1; i++) {
            data[i] = new ArrayList<>();
        }

        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT " + COLUMN_IDD002 + ", " + COLUMN_IDD003 + ", " +
                COLUMN_EAD152 + ", " +
                COLUMN_EAD153 + ", " +
                COLUMN_EAD154 + ", " +
                COLUMN_EAD155 + ", " +
                COLUMN_EAD156 +
                " FROM " + TABLE_ANSWERS +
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
            while (results.next()) {
                int firstDose = results.getInt(3);
                int secondDose = results.getInt(4);
                int thirdDose = results.getInt(5);
                int fourthDose = results.getInt(6);
                int fifthDose = results.getInt(7);

                if (firstDose > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), "1st"});
                }
                else if (secondDose > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), "2nd"});
                }
                else if (thirdDose > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), "3rd"});
                }
                else if (fourthDose > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), "4th"});
                }
                else if (fifthDose > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), "5th"});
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

    private ArrayList<SummaryList> generateLists() throws Exception {
        ArrayList<String[]>[] data = fetchData();
        ArrayList<SummaryList> lists = new ArrayList<>();

        data[0].add(0, new String[]{"Geocode", "Household ID", "Dose index"});

        lists.add(makeList(data[0],
                "Female missing any dose of tetanus toxoid",
                "Tetanus toxoid for non pregnant list one description."));
        return lists;
    }

    private SummaryList makeList(ArrayList<String[]> data, String title, String description) {
        logger.info("List: " + title + " size: " + data.size());
        String[][] listData = new String[data.size()][3];
        for (int i = 0; i < data.size(); i++) {
            listData[i][0] = data.get(i)[0];
            listData[i][1] = data.get(i)[1];
            listData[i][2] = data.get(i)[2];
        }
        return new SummaryList(report.getHeader(), title, listData, description);
    }
}

