package models.reports.skin_diseases;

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

public class SkinDiseasesGraph extends SurveyDatasource implements Graph {
    private Logger logger;
    private BaseReport report;
    private ArrayList<GraphSeries> series;
    private ArrayList<String> categories;
    private ArrayList<GraphTarget> targets;


    public SkinDiseasesGraph(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return "Prevalence (proportion) of skin diseases who remains untreated";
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

        String query = "SELECT SUM(" + COLUMN_EIB061 + "), " +
                "SUM(" + COLUMN_EIB083 + "), " +
                "SUM(" + COLUMN_EIA086 + "), " +
                "SUM(" + COLUMN_EIA106 + ") " +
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
            double[][] data = new double[2][12];

            int i = 0;
            while (resultSet.next()) {
                data[0][i] = (resultSet.getDouble(1) - resultSet.getDouble(2)) / resultSet.getDouble(1);
                data[1][i] = (resultSet.getDouble(3) - resultSet.getDouble(4)) / resultSet.getDouble(3);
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
        ArrayList<Double> under5 = new ArrayList<>();
        ArrayList<Double> over5 = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            under5.add(data[0][i]);
            over5.add(data[1][i]);
        }

        series.add(new GraphSeries<>("Children below 5 years old", under5));
        series.add(new GraphSeries<>("Children above 5 years old", over5));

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
        targets.add(new GraphTarget<>("Target A", 0.05, false));
        return targets;
    }
}

