package models.reports.maternal_and_child_death_audit;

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

public class DeathAuditGraph extends SurveyDatasource implements Graph {
    private Logger logger;
    private BaseReport report;
    private ArrayList<GraphSeries> series;
    private ArrayList<String> categories;
    private ArrayList<GraphTarget> targets;


    public DeathAuditGraph(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return "Cases of maternal, neonatal, infant and child deaths";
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

        String query = "SELECT SUM(" + COLUMN_EDA192 + "), " +
                "SUM(" + COLUMN_EDA194 + "), " +
                "SUM(" + COLUMN_EDA196 + "), " +
                "SUM(" + COLUMN_EDA198 + ") " +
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
            double[][] data = new double[4][12];

            int i = 0;
            while (resultSet.next()) {
                data[0][i] = resultSet.getInt(1);
                data[1][i] = resultSet.getInt(2);
                data[2][i] = resultSet.getInt(3);
                data[3][i] = resultSet.getInt(4);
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
        ArrayList<Double> maternalDeath = new ArrayList<>();
        ArrayList<Double> neonatalDeath = new ArrayList<>();
        ArrayList<Double> infantDeath = new ArrayList<>();
        ArrayList<Double> childDeath = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            maternalDeath.add(data[0][i]);
            neonatalDeath.add(data[1][i]);
            infantDeath.add(data[2][i]);
            childDeath.add(data[3][i]);
        }

        series.add(new GraphSeries<>("Maternal death", maternalDeath));
        series.add(new GraphSeries<>("Neonatal death", neonatalDeath));
        series.add(new GraphSeries<>("Infant death", infantDeath));
        series.add(new GraphSeries<>("Child death", childDeath));

        return series;
    }

    private ArrayList<String> generateCategories() {
        ArrayList<String> categories = new ArrayList<>();
        for (Month month: Month.values()) {
            categories.add(month.name());
        }
        return categories;
    }

    private ArrayList<GraphTarget> generateTargets() throws Exception {
        return new ArrayList<>();
    }
}
