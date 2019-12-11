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

    public BaseStatistics(BaseReport report) throws SQLException{
        this.logger = Logger.getLogger(BaseStatistics.class.getName());
        this.report = report;
        this.generalStatistics = generateGeneralStatistics();
    }

    @Override
    public GeneralStatistics getGeneralStatistics() throws SQLException{
       return generalStatistics;
    }

    private ArrayList<String> fetchGeneralStatistics() throws SQLException{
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

        try (Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(query)) {
            ArrayList<String> data = new ArrayList<>();
            if (results.next()) {
                data.add(Integer.toString(results.getInt(1)));
                data.add(Double.toString(results.getDouble(2)));
            } else {
                //ToDo: How to treat this scenario?
                System.err.println("BaseStatistics.fetchGeneralStatistics: Wrong result set");
                throw new SQLException();
            }
            return data;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        }

    }

    private GeneralStatistics generateGeneralStatistics() throws SQLException{
        ArrayList<String> data = fetchGeneralStatistics();
        GeneralStatistics generalStatistics = new GeneralStatistics(data.get(1),
                "unknown source", data.get(0));
        return generalStatistics;
    }
}
