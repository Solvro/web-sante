package models.reports.vitamin_a_and_deworming;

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

public class VitaminADewormingRelated extends SurveyDatasource implements Related {
    protected Logger logger;
    BaseReport report;
    ArrayList<SummaryList> lists;

    public VitaminADewormingRelated(BaseReport report) throws Exception{
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.lists = generateLists();
    }

    //ToDo: implement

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

        String query = "SELECT " + COLUMN_IDD002 + ", " + COLUMN_IDD003 + ", " + COLUMN_EVA002 + ", " +
                COLUMN_EVA004 + ", " + COLUMN_EVA005 +
                " FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                "\" AND (" + COLUMN_EVA002 + " > 0 OR " + COLUMN_EVA004 + " > 0 OR " + COLUMN_EVA005 + " > 0)";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            while (results.next()) {
                int vitA100 = results.getInt(3);
                int vitA200 = results.getInt(4);
                int albendazohl = results.getInt(5);

                if (vitA100 > 0) {
                    data[0].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(vitA100)});
                }
                if (vitA200 > 0) {
                    data[1].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(vitA200)});
                }
                if (albendazohl > 0) {
                    data[2].add(new String[]{results.getString(1),
                            results.getString(2), Integer.toString(albendazohl)});
                }
            }
            return data;
        } catch (SQLException exception) {
            //ToDo: issue: manage handling exceptions
            exception.printStackTrace();
            throw exception;
        }
    }

    private ArrayList<SummaryList> generateLists() throws Exception {
        ArrayList<String[]>[] data = fetchData();
        ArrayList<SummaryList> lists = new ArrayList<>();

        String[] columns = new String[]{"Geocode", "Household ID", "Nr of. children"};
        data[0].add(0, columns);
        data[1].add(0, columns);
        data[2].add(0, columns);

        lists.add(makeList(data[0],
                "Children who need Vitamin A 100.000 IU",
                "Vitamin A and Deworming list one description."));
        lists.add(makeList(data[1],
                "Children who need Vitamin A 200.000 IU",
                "Vitamin A and Deworming list two description."));
        lists.add(makeList(data[2],
                "Children who need Albendazohl tablet 400 MG",
                "Vitamin A and Deworming list three description."));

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
