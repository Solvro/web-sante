package models.reports.vitamin_a_and_deworming;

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

public class VitaminADewormingGraph extends SurveyDatasource implements Graph {
    protected Logger logger;
    BaseReport report;
    ArrayList<GraphSeries> series;
    ArrayList<String> categories;
    ArrayList<GraphTarget> targets;

    public VitaminADewormingGraph(BaseReport report) throws Exception {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return "Coverage of vitamin A supplementation and deworming";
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

        String query = "SELECT SUM(" + COLUMN_EVA001 + "), SUM(" + COLUMN_EVA002 + "), SUM("
                + COLUMN_EVA003 + "), SUM(" + COLUMN_EVA004 + "), SUM(" + COLUMN_EVA005 +
                ") FROM " + TABLE_ANSWERS +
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
                data[1][i] = (resultSet.getInt(3) - resultSet.getInt(4)) / resultSet.getDouble(3);
                data[2][i] = (resultSet.getInt(3) - resultSet.getInt(5)) / resultSet.getDouble(3);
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

    private ArrayList<GraphSeries> generateSeries() throws Exception{
        double[][] data = fetchData();

//        ALTERNATYWA DLA WYJĄTKU W fillReport()

//        int errorLimit = QUERY_ERR_LIMIT;
//        double[][] data = null;
//        while (data == null) {
//            try {
//                data = fetchData();
//            } catch (SQLTimeoutException e) {   //Should I throw other SQLExceptions?
//                try {
//                    Thread.sleep(QUERY_EXEC_TIMEOUT);
//                    if (--errorLimit == 0) {
//                        throw e;
//                    }
//                } catch (InterruptedException ex) {
//                    ex.printStackTrace();
//                    throw ex;
//                }
//            } catch (Exception e) {
//                throw e;
//            }
//        }

        ArrayList<GraphSeries> series = new ArrayList<>();
        ArrayList<Double> a1to6months = new ArrayList<>();
        ArrayList<Double> a1to5years = new ArrayList<>();
        ArrayList<Double> worms1to5years = new ArrayList<>();

        for (int i = 0; i < 12; i++) {
            a1to6months.add(data[0][i]);
            a1to5years.add(data[1][i]);
            worms1to5years.add(data[2][i]);
        }

        series.add(new GraphSeries<>("Vit A SD", a1to6months));
        series.add(new GraphSeries<>("Vit A ST", a1to5years));
        series.add(new GraphSeries<>("Deworming", worms1to5years));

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

        GraphTarget target = new GraphTarget<Double>("Target A", 0.95, true);

        targets.add(target);
        return targets;
    }
}
