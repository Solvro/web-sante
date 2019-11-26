<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingStatistics.java
package models.reports.vitamin_a_and_deworming;
=======
package models.reports.tetanus_toxoid_for_non_pregnant;
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidStatistics.java

import database.SurveyDatasource;
import models.objects.report_elements.GeneralStatistics;
import models.objects.report_elements.Target;
import models.reports.BaseReport;
import models.interfaces.Statistics;
import models.reports.BaseStatistics;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingStatistics.java
public class VitaminADewormingStatistics extends BaseStatistics {
    protected Logger logger;
    ArrayList<Target> targetPopulation;

    public VitaminADewormingStatistics(BaseReport report) throws SQLException {
=======
public class TetanusToxoidStatistics extends BaseStatistics {
    private Logger logger;
    private ArrayList<Target> targetPopulation;

    public TetanusToxoidStatistics(BaseReport report) throws SQLException {
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidStatistics.java
        super(report);
        this.logger = Logger.getLogger(this.getClass().getName());
        this.targetPopulation = generateTargetPopulation();
    }

    @Override
    public ArrayList<Target> getTargetPopulation() {
        return targetPopulation;
    }

    private ArrayList<String> fetchTargetPopulation() throws SQLException{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingStatistics.java
        String query = "SELECT SUM(" + COLUMN_EVA001 + "), SUM(" + COLUMN_EVA003 +
                ") FROM " + TABLE_ANSWERS +
=======
        String query = "SELECT SUM(" + COLUMN_EAD149 + ") " +
                "FROM " + TABLE_ANSWERS +
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidStatistics.java
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        try(Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> data = new ArrayList<>();
            if (results.next()) {
                data.add(Integer.toString(results.getInt(1)));
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingStatistics.java
                data.add(Integer.toString(results.getInt(2)));
=======
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidStatistics.java
            } else {
                //ToDo: issue: manage handling exceptions
                throw new SQLException();
            }
            return data;

        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        }
    }

    private ArrayList<Target> generateTargetPopulation() throws SQLException{
        ArrayList<String> data = fetchTargetPopulation();
        ArrayList<Target> targets = new ArrayList<>();
<<<<<<< HEAD:reporting-system/MCH/src/models/reports/vitamin_a_and_deworming/VitaminADewormingStatistics.java
        targets.add(new Target("Children 6-12 months old", data.get(0)));
        targets.add(new Target("Children 1-5 years old", data.get(1)));
=======
        targets.add(new Target("Females 15-45 years", data.get(0)));
>>>>>>> #35 | Report 'Tetanus toxoid for non pregnant' implemented:reporting-system/MCH/src/models/reports/tetanus_toxoid_for_non_pregnant/TetanusToxoidStatistics.java
        return targets;
    }
}

