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
    ArrayList<SummaryList> relatedList;

    public VitaminADewormingRelated(BaseReport report) throws Exception{
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.relatedList = generateLists();
    }

    @Override
    public ArrayList<SummaryList> getRelatedLists() {
<<<<<<< HEAD
        return this.relatedList;
=======
        return new ArrayList<>();
>>>>>>> #32 | Report 'Primary and secondary education' implemented
    }

    @Override
    public ArrayList<ReportType> getRelatedReports() {
        return new ArrayList<>();
<<<<<<< HEAD
    }

    private ArrayList<String[]>[] fetchData() throws Exception{
        ArrayList<String[]>[] data = new ArrayList[3];
        for (int i = 0; i < 3; i++) {
            data[i] = new ArrayList<>();
        }
        int vitA100ListIndex = 0;
        int vitA200ListIndex = 1;
        int albendazohlListIndex = 2;

        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        int cluserGeocodeIndex = 1;
        int hoseholdCodeIndex = 2;
        int childsMissVitA100Index = 3;
        int childsMissVitA200Index = 4;
        int childsMissAlbendazohlIndex = 5;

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
                int vitA100 = results.getInt(childsMissVitA100Index);
                int vitA200 = results.getInt(childsMissVitA200Index);
                int albendazohl = results.getInt(childsMissAlbendazohlIndex);

                if (vitA100 > 0) {
                    data[vitA100ListIndex].add(new String[]{results.getString(cluserGeocodeIndex),
                            results.getString(hoseholdCodeIndex), Integer.toString(vitA100)});
                }
                if (vitA200 > 0) {
                    data[vitA200ListIndex].add(new String[]{results.getString(cluserGeocodeIndex),
                            results.getString(hoseholdCodeIndex), Integer.toString(vitA200)});
                }
                if (albendazohl > 0) {
                    data[albendazohlListIndex].add(new String[]{results.getString(cluserGeocodeIndex),
                            results.getString(hoseholdCodeIndex), Integer.toString(albendazohl)});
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
        ArrayList<SummaryList> relatedList = new ArrayList<>();

        int vitA100ListIndex = 0;
        int vitA200ListIndex = 1;
        int albendazohlListIndex = 2;

        String[] columns = new String[]{"Geocode", "Household ID", "Nr of. children"};
        data[vitA100ListIndex].add(0, columns);
        data[vitA200ListIndex].add(0, columns);
        data[albendazohlListIndex].add(0, columns);

        relatedList.add(makeList(data[vitA100ListIndex],
                "Children who need Vitamin A 100.000 IU",
                "Vitamin A and Deworming list one description."));
        relatedList.add(makeList(data[vitA200ListIndex],
                "Children who need Vitamin A 200.000 IU",
                "Vitamin A and Deworming list two description."));
        relatedList.add(makeList(data[albendazohlListIndex],
                "Children who need Albendazohl tablet 400 MG",
                "Vitamin A and Deworming list three description."));

        return relatedList;
=======
>>>>>>> #32 | Report 'Primary and secondary education' implemented
    }

    private SummaryList makeList(ArrayList<String[]> data, String title, String description) {
        logger.info("List: " + title + " size: " + data.size());
        String[][] listData = new String[data.size()][3];

        int geocodeIndex = 0;
        int householdIndex = 1;
        int nrOfChildernIndex = 2;
        for (int i = 0; i < data.size(); i++) {
            listData[i][geocodeIndex] = data.get(i)[geocodeIndex];
            listData[i][householdIndex] = data.get(i)[householdIndex];
            listData[i][nrOfChildernIndex] = data.get(i)[nrOfChildernIndex];
        }
        return new SummaryList(report.getHeader(), title, listData, description);
    }
}
