package models.reports.polio_immunizations;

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
import java.util.*;
import java.util.logging.Logger;

public class PolioImmunizationsGraph  extends SurveyDatasource implements Graph {
    private Logger logger;
    private BaseReport report;
    private ArrayList<GraphSeries> series;
    private ArrayList<String> categories;
    private ArrayList<GraphTarget> targets;
    private final String graphTitle = "Coverage of immunization with polio vaccines";

    PolioImmunizationsGraph(BaseReport report) throws SQLException, InvalidGraphTargetException {
        this.logger = Logger.getLogger(this.getClass().getName());
        this.report = report;
        this.series = generateSeries();
        this.categories = generateCategories();
        this.targets = generateTargets();
    }

    @Override
    public String getTitle() {
        return graphTitle;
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

    private ArrayList<ArrayList<Double>> fetchData() throws SQLException {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_ECC018 + ")," + //Sum children older than 1 months
                "SUM(" + COLUMN_ECC020 + "), " +    //Sum children older than 1 month not given OPV
                "SUM(" + COLUMN_ECC022 + "), " +    //Sum children older than 2 month
                "SUM(" + COLUMN_ECC024 + "), " +    //Sum children older than 2 month not given OPV
                "SUM(" + COLUMN_ECC026 + "), " +    //Sum children older than 3 month
                "SUM(" + COLUMN_ECC028 + "), " +    //Sum children older than 3 month not given OPV
                "SUM(" + COLUMN_ECC029 + ") " +     //Sum children older than 3 month not given IPV
                "FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter +
                "\" GROUP BY " + COLUMN_IDD001 +
                " ORDER BY " + COLUMN_IDD001 + " ASC";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

        Statement statement = null;
        ResultSet resultSet = null;

        int graphSeriesCount = 4;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            resultSet = statement.executeQuery(query);

            ArrayList<ArrayList<Double>> data = new ArrayList();
            for (int seriesIter = 0; seriesIter < graphSeriesCount; seriesIter++) {
                data.add(new ArrayList<>());
            }

            while (resultSet.next()) {
                double allChildrenFirstMonth = resultSet.getDouble(1);
                double firstMonthNoOPV = resultSet.getDouble(2);
                double allChildrenSecondMonths = resultSet.getDouble(3);
                double secondMonthNoOPV = resultSet.getDouble(4);
                double allChildrenThirdMonth = resultSet.getDouble(5);
                double thirdMonthNoOPV = resultSet.getDouble(6);
                double thirdMonthNoIPV = resultSet.getDouble(7);

                Deque<Double> series = new ArrayDeque<>();
                series.push((allChildrenFirstMonth - firstMonthNoOPV) / allChildrenFirstMonth);
                series.push((allChildrenSecondMonths - secondMonthNoOPV) / allChildrenSecondMonths);
                series.push((allChildrenThirdMonth - thirdMonthNoOPV) / allChildrenThirdMonth);
                series.push((allChildrenThirdMonth - thirdMonthNoIPV) / allChildrenThirdMonth);

                for(ArrayList<Double> dataRow: data) {
                    dataRow.add(series.pop());
                }
            }

            return data;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        } finally {
            handleQueryElements(statement, resultSet);
        }
    }

    private ArrayList<GraphSeries> generateSeries() throws SQLException {
        final String graphSeriesPattern = "%s dose of oral polio vaccine";
        ArrayList<ArrayList<Double>> data = fetchData();

        ArrayList<GraphSeries> graphSeries = new ArrayList<>();
        Deque<String> labels = new ArrayDeque<>();
        for(String numerical: new String[]{"1st", "2nd", "3rd"}) {
            labels.push(String.format(graphSeriesPattern, numerical));
        }
        labels.push("Dose of inactivated (injectable) polio vaccine");

        for(ArrayList<Double> series: data) {
            graphSeries.add(new GraphSeries<>(labels.pop(), series));
        }

        return graphSeries;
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

        GraphTarget target = new GraphTarget<>("Target A", 0.95, true);

        targets.add(target);
        return targets;
    }
}
