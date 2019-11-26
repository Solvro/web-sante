<<<<<<< HEAD
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
package models.reports.vitamin_a_and_deworming;
=======
package models.reports.tetanus_toxoid_for_non_pregnant;
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidNeeds.java
=======
package models.reports.vitamin_a_and_deworming;
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented

import database.Datasource;
import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
<<<<<<< HEAD
import java.util.logging.Logger;

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
public class VitaminADewormingNeeds extends SurveyDatasource implements Needs {
    protected Logger logger;
=======

public class VitaminADewormingNeeds extends SurveyDatasource implements Needs {
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
    BaseReport report;
    ArrayList<Need> needs;

    public VitaminADewormingNeeds(BaseReport report) throws SQLException{
<<<<<<< HEAD
=======
public class TetanusToxoidNeeds extends SurveyDatasource implements Needs {
    private Logger logger;
    private BaseReport report;
    private ArrayList<Need> needs;

    public TetanusToxoidNeeds(BaseReport report) throws SQLException {
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidNeeds.java
        this.logger = Logger.getLogger(this.getClass().getName());
=======
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
        this.report = report;
        this.needs = generateNeeds();
    }

    @Override
    public String getTitle() {
<<<<<<< HEAD
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
        return null;
=======
        return "Number of females 15-45 old missing:";
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidNeeds.java
=======
        return null;
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
    }

    @Override
    public String getGeneralTarget() {
<<<<<<< HEAD
        return "0";
=======
        return null;
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
    }

    @Override
    public ArrayList<Need> getNeeds() {
        return this.needs;
    }

    private ArrayList<String> fetchNeeds() throws SQLException{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

<<<<<<< HEAD
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
=======
        String query = "SELECT SUM(" + COLUMN_EAD152 + "), " +
                "SUM(" + COLUMN_EAD153 + "), " +
                "SUM(" + COLUMN_EAD154 + "), " +
                "SUM(" + COLUMN_EAD155 + "), " +
                "SUM(" + COLUMN_EAD156 + ") " +
                "FROM " + TABLE_ANSWERS +
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidNeeds.java
=======
        String query = "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

<<<<<<< HEAD
        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);
=======
        System.out.println("VitaminADewormingNeeds.fetchNeeds.geoCodeFilter: " + geoCodeFilter);

        System.out.println("Query: " + query);
        System.out.println("query1: " + "SELECT SUM(" + COLUMN_EVA002 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +") FROM " +
                TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" AND " + COLUMN_IDD001 +
                " LIKE \"" + report.getHeader().getMonth().getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                geoCodeFilter + "\"");
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> needs = new ArrayList<>();
            if (results.next()) {
<<<<<<< HEAD
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
=======
                needs.add(Integer.toString(results.getInt(1)));
                needs.add(Integer.toString(results.getInt(2)));
                needs.add(Integer.toString(results.getInt(3)));
                needs.add(Integer.toString(results.getInt(4)));
                needs.add(Integer.toString(results.getInt(5)));
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidNeeds.java
            } else {
                //ToDo: Issue: handling exceptions
=======
                needs.add(Double.toString(results.getInt(1)));
                needs.add(Double.toString(results.getInt(2)));
                needs.add(Double.toString(results.getInt(3)));
            } else {
                //ToDo: How to treat this scenario?
                System.err.println("VitaminADewormingNeeds.fetchNeeds: Wrong result set");
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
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
<<<<<<< HEAD
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingNeeds.java
=======
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
        needs.add(new Need("No. of children 6-12 month who need Vitamin A: ",
                data.get(0), "TARGET B: 0"));
        needs.add(new Need("No. of children 1-5 years old who need Vitamin A: ",
                data.get(1), "TARGET B: 0"));
        needs.add(new Need("No. of children 1-5 years old who need Albendazohl: ",
                data.get(2), "TARGET B: 0"));
        needs.add(new Need("Total no. of children who need Albendazohl or/and Vitamin A: ",
                "unknown source", "TARGET B: 0"));
        return needs;
    }
}
<<<<<<< HEAD
=======
        needs.add(new Need("1st dose of tetanus toxoid: ",
                data.get(0)));
        needs.add(new Need("2nd dose of tetanus toxoid: ",
                data.get(1)));
        needs.add(new Need("3rd dose of tetanus toxoid: ",
                data.get(2)));
        needs.add(new Need("4th dose of tetanus toxoid: ",
                data.get(3)));
        needs.add(new Need("5th dose of tetanus toxoid: ",
                data.get(4)));
        return needs;
    }
}


>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidNeeds.java
=======
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented
