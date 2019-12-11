package models.reports.newbon_care_postnatal_care_and_care_seeking;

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

public class NewbornCarePCAndCS_Related extends SurveyDatasource implements Related {
    private Logger logger;
    private BaseReport report;
    private ArrayList<SummaryList> lists;

    public NewbornCarePCAndCS_Related(BaseReport report) throws Exception {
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

    private ArrayList<String[]>[] fetchData() throws SQLException {
        ArrayList<String[]>[] data = new ArrayList[2];
        for (int i = 0; i < 2; i++) {
            data[i] = new ArrayList<>();
        }

        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT " + COLUMN_IDD002 + ", " + COLUMN_IDD003 + ", " +
                COLUMN_ENC010 + ", " +
                COLUMN_ENC015 +
                " FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"" +
                " AND  (" + COLUMN_ENC010 + " > 0 OR " + COLUMN_ENC015 + " > 0)";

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
                int postnatal = results.getInt(3);
                int doctor = results.getInt(4);

                if (postnatal > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(postnatal)});
                }
                if (doctor > 0) {
                    data[1].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(doctor)});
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

        data[0].add(0, new String[]{"Geocode", "Household ID", "Nr of newborns"});
        data[1].add(0, new String[]{"Geocode", "Household ID", "Nr of newborns"});

        lists.add(makeList(data[0],
                "Newborns who need postnatal visits",
                "Newborn care: postnatal care & care-seeking list one description."));
        lists.add(makeList(data[1],
                "Sick newborns who need doctor's consultation",
                "Newborn care: postnatal care & care-seeking list two description."));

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

