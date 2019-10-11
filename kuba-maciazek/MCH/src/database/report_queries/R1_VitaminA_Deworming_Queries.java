package database.report_queries;

import database.AdministrationLevelModels.*;
import database.Datasource;
import database.LimeSurveyDatasource;
import database.Month;
import database.Year;
import reports.report_elements.GeneralStatistics;
import reports.report_elements.Graph;
import reports.report_elements.NeedsAssesment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class R1_VitaminA_Deworming_Queries extends LimeSurveyDatasource {
    public static NeedsAssesment getNeedsAssesment(Province province, District district, LLG llg, Ward ward,
                                                      CensusUnit censusUnit, Year year, Month month) throws Exception{
        String geoCodeFilter = getGeoCodeFilter(province, district, llg, ward, censusUnit);
        System.out.println("R1_VitaminA_Deworming_Queries.getNeedsAssesment.geoCodeFilter: " + geoCodeFilter);
        System.out.println("SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +") FROM " +
                TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + year.getCode() + "\" AND " + COLUMN_IDD001 +
                " LIKE \"" + month.getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                geoCodeFilter + "\"");

        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +") FROM " +
                     TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + year.getCode() + "\" AND " + COLUMN_IDD001 +
                     " LIKE \"" + month.getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                     geoCodeFilter + "\"")) {
            NeedsAssesment needs = new NeedsAssesment("NEEDS ASSESMENT");
            if (results.next()) {
                                needs.addNeed("No. of children 6-12 month who need Vitamin A: ", Double.toString(results.getInt(1)), "TARGET B: 0");
                needs.addNeed("No. of children 1-5 years old who need Vitamin A: ", Double.toString(results.getInt(2)), "TARGET B: 0");
                needs.addNeed("No. of children 1-5 years old who need Albendazohl: ", Double.toString(results.getInt(3)), "TARGET B: 0");
                needs.addNeed("Total no. of children who need Albendazohl or/and Vitamin A: ", "unknown source", "TARGET B: 0");
            } else {
                throw new Exception("Needs assessment not found!");
            }
            return needs;
        } catch (SQLException exception) {
            throw exception;
        }
    }

    public static Graph getGraphData(Province province, District district, LLG llg, Ward ward,
                                     CensusUnit censusUnit, Year year) throws Exception {
        String geoCodeFilter = getGeoCodeFilter(province, district, llg, ward, censusUnit);

        System.out.println("SELECT SUM(" + COLUMN_EVA001 + "), SUM(" + COLUMN_EVA002 + ")," +
                "SUM(" + COLUMN_EVA003 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + year.getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                "\" GROUP BY " + COLUMN_IDD001 + " ORDER BY " + COLUMN_IDD001 + " ASC");
        try (Statement statement = Datasource.connection.createStatement();
             ResultSet results = statement.executeQuery("SELECT SUM(" + COLUMN_EVA001 + "), SUM(" + COLUMN_EVA002 + ")," +
                     "SUM(" + COLUMN_EVA003 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +") FROM " + TABLE_ANSWERS +
                     " WHERE " + COLUMN_IDD000 + " LIKE \"" + year.getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                     "\" GROUP BY " + COLUMN_IDD001 + " ORDER BY " + COLUMN_IDD001 + " ASC")) {

            /*NeedsAssesment needs = new NeedsAssesment("NEEDS ASSESMENT");
            if (results.next()) {
                needs.addNeed("No. of children 6-12 month who need Vitamin A: ", Double.toString(results.getInt(1)), "TARGET B: 0");
                needs.addNeed("No. of children 1-5 years old who need Vitamin A: ", Double.toString(results.getInt(2)), "TARGET B: 0");
                needs.addNeed("No. of children 1-5 years old who need Albendazohl: ", Double.toString(results.getInt(3)), "TARGET B: 0");
                needs.addNeed("Total no. of children who need Albendazohl or/and Vitamin A: ", "unknown source", "TARGET B: 0");
            } else {
                throw new Exception("Needs assessment not found!");
            }*/
            return null;
        } catch (SQLException exception) {
            throw exception;
        }
    }
}
