package models.reports.newborn_care_breastfeeding_and_kmc;

import database.SurveyDatasource;
import database.reporting_period.Month;
import models.interfaces.Graph;
import models.objects.report_elements.GraphSeries;
import models.objects.report_elements.GraphTarget;
import models.reports.BaseReport;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class NewbornCareBreastfeedingAndKmcGraph extends SurveyDatasource implements Graph {
    private Logger logger;
    private BaseReport report;
    private ArrayList<GraphSeries> series;
    private ArrayList<String> categories;
    private ArrayList<GraphTarget> targets;

    public NewbornCareBreastfeedingAndKmcGraph(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return "Breastfeeding of newborns and kangaroo mother care";
    }

    @Override
    public ArrayList<GraphTarget> getTargets() {
        return targets;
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

        String query = "SELECT SUM(" + COLUMN_ENC006 + "), " +
                "SUM(" + COLUMN_ENC007 + "), " +
                "SUM(" + COLUMN_ENC008 + "), " +
                "SUM(" + COLUMN_ENC009 + ") " +
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                "\" GROUP BY " + COLUMN_IDD001 +
                " ORDER BY " + COLUMN_IDD001 + " ASC";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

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
                data[0][i] = (resultSet.getInt(1) - resultSet.getInt(2)) / resultSet.getDouble(1);
                data[1][i] = (resultSet.getInt(1) - resultSet.getInt(3)) / resultSet.getDouble(1);
                data[2][i] = (resultSet.getInt(1) - resultSet.getInt(4)) / resultSet.getDouble(1);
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
        ArrayList<Double> startedBreastfeeding = new ArrayList<>();
        ArrayList<Double> gettingNoOtherFood = new ArrayList<>();
        ArrayList<Double> receivingKMC = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            startedBreastfeeding.add(data[0][i]);
            gettingNoOtherFood.add(data[1][i]);
            receivingKMC.add(data[2][i]);
        }

        series.add(new GraphSeries<>("Newborns who started breastfeeding within 1 hour after delivery", startedBreastfeeding));
        series.add(new GraphSeries<>("Newborns getting no other food than breastmilk", gettingNoOtherFood));
        series.add(new GraphSeries<>("Children with low weight receiving kangaroo care", receivingKMC));

        return series;
    }

    private ArrayList<String> generateCategories() {
        ArrayList<String> categories = new ArrayList<>();
        for (Month month: Month.values()) {
            categories.add(month.name());
        }
        return categories;
    }

    private ArrayList<GraphTarget> generateTargets() throws Exception{
        ArrayList<GraphTarget> targets = new ArrayList<>();
        targets.add(new GraphTarget<>("Target A", 0.95, true));
        return targets;
    }
}

