package models.reports;

import database.Datasource;
import database.SurveyDatasource;
import models.interfaces.Statistics;
import models.objects.report_elements.GeneralStatistics;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public abstract class BaseStatistics extends SurveyDatasource implements Statistics {
    protected Logger logger;
    protected BaseReport report;
    protected GeneralStatistics generalStatistics;

    public BaseStatistics(BaseReport report) throws Exception{
        this.logger = Logger.getLogger(BaseStatistics.class.getName());
        this.report = report;
        this.generalStatistics = generateGeneralStatistics();
    }

    @Override
    public GeneralStatistics getGeneralStatistics() {
       return generalStatistics;
    }

    private ArrayList<String> fetchGeneralStatistics() throws Exception{
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT COUNT(" + COLUMN_IDD000 + "), SUM(" + COLUMN_ETO177 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);
        logger.info("Query2: " + "SELECT COUNT(" + COLUMN_IDD000 + "), SUM(" + COLUMN_ETO177 +") FROM " +
                TABLE_ANSWERS + " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" AND " + COLUMN_IDD001 +
                " LIKE \"" + report.getHeader().getMonth().getCode() + "\" AND " + COLUMN_IDD002 + " LIKE \"" +
                geoCodeFilter + "\" GROUP BY " + COLUMN_IDD001);

        Statement statement = null;
        ResultSet resultSet = null;

        try {
            statement = connection.createStatement();
            statement.setQueryTimeout(QUERY_TIMEOUT);
            logger.info("Query timeout: "+ statement.getQueryTimeout());
            resultSet = statement.executeQuery(query);
            ArrayList<String> data = new ArrayList<>();
            if (resultSet.next()) {
                data.add(Integer.toString(resultSet.getInt(1)));
                data.add(Double.toString(resultSet.getDouble(2)));
            } else {
                throw new InvalidResultSetException("BaseStatistics.fetchGeneralStatistics: Wrong result set");
            }
            return data;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        } finally {
            handleQueryElements(statement, resultSet);
        }
    }

    private GeneralStatistics generateGeneralStatistics() throws Exception{
        ArrayList<String> data = fetchGeneralStatistics();
        GeneralStatistics generalStatistics = new GeneralStatistics(data.get(1),
                "unknown source", data.get(0));
        return generalStatistics;
    }
}
