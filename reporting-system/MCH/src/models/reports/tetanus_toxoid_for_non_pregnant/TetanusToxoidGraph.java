package models.reports.tetanus_toxoid_for_non_pregnant;

import database.SurveyDatasource;
import database.reporting_period.Month;
import models.interfaces.Graph;
import models.objects.report_elements.GraphSeries;
import models.objects.report_elements.GraphTarget;
import models.objects.report_elements.InvalidGraphTargetException;
import models.reports.BaseReport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class TetanusToxoidGraph extends SurveyDatasource implements Graph {
    private Logger logger;
    private BaseReport report;
    private ArrayList<GraphSeries> series;
    private ArrayList<String> categories;
    private ArrayList<GraphTarget> targets;


    public TetanusToxoidGraph(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return "Coverage of tetanus toxoid immunizations in females";
    }

    @Override
    public ArrayList<GraphTarget> getTargets() {
        return this.targets;
    }

    @Override
    public ArrayList<GraphSeries> getSeries() {
        return this.series;
    }

    @Override
    public ArrayList<String> getCategories() {
        return this.categories;
    }

    private double[][] fetchData() throws Exception {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EAD149 + "), " +  // All females 15-45 years old
                "SUM(" + COLUMN_EAD152 + "), " +				// Females 15-45 who didn`t get 1 Tetanus toxoid injection
                "SUM(" + COLUMN_EAD153 + "), " +				// Females 15-45 who didn`t get 2 Tetanus toxoid injection
                "SUM(" + COLUMN_EAD154 + "), " +				// Females 15-45 who didn`t get 3 Tetanus toxoid injection
                "SUM(" + COLUMN_EAD155 + "), " +				// Females 15-45 who didn`t get 4 Tetanus toxoid injection
                "SUM(" + COLUMN_EAD156 + ") " + 				// Females 15-45 who didn`t get 5 Tetanus toxoid injection
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                "\" GROUP BY " + COLUMN_IDD001 +
                " ORDER BY " + COLUMN_IDD001 + " ASC;";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: " + query);

        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            logger.info("Query timeout: "+ statement.getQueryTimeout());
            resultSet = statement.executeQuery(query);
            double[][] data = new double[5][12];

            int i = 0;
            while (resultSet.next()) {
                data[0][i] = (resultSet.getDouble(1) - resultSet.getDouble(2)) / resultSet.getDouble(1);
                data[1][i] = (resultSet.getDouble(1) - resultSet.getDouble(3)) / resultSet.getDouble(1);
                data[2][i] = (resultSet.getDouble(1) - resultSet.getDouble(4)) / resultSet.getDouble(1);
                data[3][i] = (resultSet.getDouble(1) - resultSet.getDouble(5)) / resultSet.getDouble(1);
                data[4][i] = (resultSet.getDouble(1) - resultSet.getDouble(6)) / resultSet.getDouble(1);
                i++;
            }
            return data;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        } finally {
            handleQueryElements(statement, resultSet);
        }
    }

    private ArrayList<GraphSeries> generateSeries() throws Exception {
        double[][] data = fetchData();
        ArrayList<GraphSeries> series = new ArrayList<>();
        ArrayList<Double> firstDose = new ArrayList<>();
        ArrayList<Double> secondDose = new ArrayList<>();
        ArrayList<Double> thirdDose = new ArrayList<>();
        ArrayList<Double> fourthDose = new ArrayList<>();
        ArrayList<Double> fifthDose = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            firstDose.add(data[0][i]);
            secondDose.add(data[1][i]);
            thirdDose.add(data[2][i]);
            fourthDose.add(data[3][i]);
            fifthDose.add(data[4][i]);
        }
        series.add(new GraphSeries<>("1st dose of tetanus toxoid", firstDose));
        series.add(new GraphSeries<>("2nd dose of tetanus toxoid", secondDose));
        series.add(new GraphSeries<>("3rd dose of tetanus toxoid", thirdDose));
        series.add(new GraphSeries<>("4th dose of tetanus toxoid", fourthDose));
        series.add(new GraphSeries<>("5th dose of tetanus toxoid", fifthDose));

        return series;
    }

    private ArrayList<String> generateCategories() {
        ArrayList<String> categories = new ArrayList<>();
        for (Month month: Month.values()) {
            categories.add(month.name());
        }
        return categories;
    }

    private ArrayList<GraphTarget> generateTargets() throws InvalidGraphTargetException {
        ArrayList<GraphTarget> targets = new ArrayList<>();
        targets.add(new GraphTarget<>("Target A", 0.95, true));
        return targets;
    }
}

