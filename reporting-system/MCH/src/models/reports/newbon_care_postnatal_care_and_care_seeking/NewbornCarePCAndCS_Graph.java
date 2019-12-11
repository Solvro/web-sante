package models.reports.newbon_care_postnatal_care_and_care_seeking;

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

import database.SurveyDatasource;

public class NewbornCarePCAndCS_Graph extends SurveyDatasource implements Graph {
    private Logger logger;
    private BaseReport report;
    private ArrayList<GraphSeries> series;
    private ArrayList<String> categories;
    private ArrayList<GraphTarget> targets;


    public NewbornCarePCAndCS_Graph(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return "Postnatal visits and care seeking behaviour";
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

        String query = "SELECT SUM(" + COLUMN_ENC006 + "), " +  // All children 0-1 months
                "SUM(" + COLUMN_ENC010 + "), " +                // Newborns who were not seen by health worker at least twice since born
                "SUM(" + COLUMN_ENC011 + "), " +                // Newborns who were not seen by health worker during 7 days after born
                "SUM(" + COLUMN_ENC015 + ") " +                 // Newborns who were not seen by health worker and were sick
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode()+
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"" +
                " GROUP BY " + COLUMN_IDD001;

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: " + query);

        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            logger.info("Query timeout: "+ statement.getQueryTimeout());
            resultSet = statement.executeQuery(query);
            double[][] data = new double[3][12];

            int i = 0;
            while (resultSet.next()) {
                data[0][i] = (resultSet.getDouble(1) - resultSet.getDouble(2)) /resultSet.getDouble(1);
                data[1][i] = (resultSet.getDouble(1) - resultSet.getDouble(3)) /resultSet.getDouble(1);
                data[2][i] = (resultSet.getDouble(1) - resultSet.getDouble(4)) /resultSet.getDouble(1);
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
        ArrayList<Double> seenTwice = new ArrayList<>();
        ArrayList<Double> seenDuring7Days = new ArrayList<>();
        ArrayList<Double> wereSick = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            seenTwice.add(data[0][i]);
            seenDuring7Days.add(data[1][i]);
            wereSick.add(data[2][i]);
        }

        series.add(new GraphSeries<>("Newborns who were seen by health worker at least twice", seenTwice));
        series.add(new GraphSeries<>("Newborns who were seen by health worker during 7 days after delivery", seenDuring7Days));
        series.add(new GraphSeries<>("Newborns who were sick and were seen by doctor", wereSick));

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

