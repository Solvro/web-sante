package models.reports.vitamin_a_and_deworming;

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
<<<<<<< HEAD
import java.util.logging.Logger;

public class VitaminADewormingStatistics extends BaseStatistics {
    protected Logger logger;
=======

public class VitaminADewormingStatistics extends BaseStatistics {
<<<<<<< HEAD
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
=======
>>>>>>> #47 | Resolved conflicts
>>>>>>> 43-maternal-and-child-death-audit
    ArrayList<Target> targetPopulation;

    public VitaminADewormingStatistics(BaseReport report) throws SQLException {
        super(report);
<<<<<<< HEAD
        this.logger = Logger.getLogger(this.getClass().getName());
=======
<<<<<<< HEAD
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
=======
>>>>>>> #47 | Resolved conflicts
>>>>>>> 43-maternal-and-child-death-audit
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

        String query = "SELECT SUM(" + COLUMN_EVA001 + "), SUM(" + COLUMN_EVA003 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

<<<<<<< HEAD
        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);
=======
        System.out.println("VitaminADeworming.fetchTargetPopulation.geoCodeFilter: " + geoCodeFilter);
        System.out.println("Query: "+ query);
<<<<<<< HEAD
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
=======
>>>>>>> #47 | Resolved conflicts
>>>>>>> 43-maternal-and-child-death-audit

        try(Statement statement = connection.createStatement();
            ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> data = new ArrayList<>();
            if (results.next()) {
                data.add(Integer.toString(results.getInt(1)));
            } else {
<<<<<<< HEAD
                //ToDo: issue: manage handling exceptions
=======
                //ToDo: How to treat this scenario?
                System.err.println("VitaminADeworming.fetchTargetPopulation: Wrong result set");
<<<<<<< HEAD
>>>>>>> #36 | Report 'Children immunizations' implemented, waiting for response from Doctor
=======
>>>>>>> #47 | Resolved conflicts
>>>>>>> 43-maternal-and-child-death-audit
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
        targets.add(new Target("Children 6-12 months old", data.get(0)));
        targets.add(new Target("Children 1-5 years old", data.get(1)));
        return targets;
    }
}
