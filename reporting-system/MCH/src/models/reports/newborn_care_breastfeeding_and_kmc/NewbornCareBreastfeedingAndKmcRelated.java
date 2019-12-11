package models.reports.newborn_care_breastfeeding_and_kmc;

import database.SurveyDatasource;
import models.interfaces.Related;
import models.objects.report_elements.SummaryList;
import models.reports.BaseReport;
import models.reports.ReportType;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class NewbornCareBreastfeedingAndKmcRelated extends SurveyDatasource implements Related {
    private Logger logger;
    private BaseReport report;
    private ArrayList<SummaryList> lists;

    public NewbornCareBreastfeedingAndKmcRelated(BaseReport report) throws Exception{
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

    private ArrayList<String[]>[] fetchData() throws Exception{
        ArrayList<String[]>[] data = new ArrayList[3];
        for (int i = 0; i < 3; i++) {
            data[i] = new ArrayList<>();
        }

        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT " + COLUMN_IDD002 + ", " +
                COLUMN_IDD003 + ", " +
                COLUMN_ENC008 + ", " +
                COLUMN_ENC009 +
                " FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                "\" AND (" + COLUMN_ENC008 + " > 0 OR " + COLUMN_ENC009 + " > 0)";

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
                int needConsultation = results.getInt(3);
                int needKMC = results.getInt(4);

                if (needConsultation > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(needConsultation)});
                }
                if (needKMC > 0) {
                    data[1].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(needKMC)});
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

        data[0].add(0, new String[]{"Geocode", "Household ID", "Nr of. children"});
        data[1].add(0, new String[]{"Geocode", "Household ID", "Nr of. children"});

        lists.add(makeList(data[0],
                "Children who need breastfeeding consultation",
                "Newborn Care: Breastfeeding and KMC list one description."));
        lists.add(makeList(data[1],
                "Children who need Kangaroo Mother Care",
                "Newborn Care: Breastfeeding and KMC list two description."));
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

