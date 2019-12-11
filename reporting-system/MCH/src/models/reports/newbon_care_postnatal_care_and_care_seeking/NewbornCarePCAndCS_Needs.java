<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
package models.reports.vitamin_a_and_deworming;
=======
package models.reports.newbon_care_postnatal_care_and_care_seeking;
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Needs.java

import database.Datasource;
import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
public class VitaminADewormingNeeds extends SurveyDatasource implements Needs {
    protected Logger logger;
    BaseReport report;
    ArrayList<Need> needs;

    public VitaminADewormingNeeds(BaseReport report) throws SQLException{
=======
public class NewbornCarePCAndCS_Needs extends SurveyDatasource implements Needs {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Need> needs;

    public NewbornCarePCAndCS_Needs(BaseReport report) throws SQLException {
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Needs.java
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
        return null;
=======
        return "Needs number of newborns";
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Needs.java
    }

    @Override
    public String getGeneralTarget() {
        return null;
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws SQLException {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
=======
        String query = "SELECT SUM(" + COLUMN_ENC010  + "), " +
                "SUM(" + COLUMN_ENC011 + "), " +
                "SUM(" +  COLUMN_ENC015 + ") " +
                "FROM " + TABLE_ANSWERS +
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Needs.java
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
=======
                needs.add(Integer.toString(results.getInt(1)));
                needs.add(Integer.toString(results.getInt(2)));
                needs.add(Integer.toString(results.getInt(3)));
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Needs.java
            } else {
                //ToDo: Issue: handling exceptions
                throw new SQLException();
            }
            return needs;
        } catch (SQLException exception) {
            System.err.println(exception.getMessage());
            throw exception;
        }
    }

    private ArrayList<Need> generateNeeds() throws SQLException {
        ArrayList<String> data = fetchNeeds();
        ArrayList<Need> needs = new ArrayList<>();
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
        needs.add(new Need("No. of children 6-12 month who need Vitamin A: ",
                data.get(0), "TARGET B: 0"));
        needs.add(new Need("No. of children 1-5 years old who need Vitamin A: ",
                data.get(1), "TARGET B: 0"));
        needs.add(new Need("No. of children 1-5 years old who need Albendazohl: ",
                data.get(2), "TARGET B: 0"));
        needs.add(new Need("Total no. of children who need Albendazohl or/and Vitamin A: ",
                "unknown source", "TARGET B: 0"));
=======
        needs.add(new Need("who weren't seen at least twice by health worker since born: ",
                data.get(0), "TARGET A: 0"));
        needs.add(new Need("who weren't seen by health worker during 7 days after birth: ",
                data.get(1), "TARGET A: 0"));
        needs.add(new Need("who were/are sick and weren't seen by heath worker: ",
                data.get(2), "TARGET B: 0"));
>>>>>>> #33 | Report 'Newborn care: postnatal care & care seeking' implemented:reporting-system/MCH/src/models/reports/newbon_care_postnatal_care_and_care_seeking/NewbornCarePCAndCS_Needs.java
        return needs;
    }
}
