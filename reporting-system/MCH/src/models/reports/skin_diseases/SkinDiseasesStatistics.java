package models.reports.skin_diseases;

import models.objects.report_elements.Target;
import models.reports.BaseReport;
import models.reports.BaseStatistics;
import models.reports.InvalidResultSetException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

public class SkinDiseasesStatistics extends BaseStatistics {
    private Logger logger;
    private ArrayList<Target> targetPopulation;

    public SkinDiseasesStatistics(BaseReport report) throws Exception {
        super(report);
        this.logger = Logger.getLogger(this.getClass().getName());
        this.targetPopulation = generateTargetPopulation();
    }

    @Override
    public ArrayList<Target> getTargetPopulation() {
        return targetPopulation;
    }

    private ArrayList<String> fetchTargetPopulation() throws Exception {
        String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
                report.getHeader().getDistrict(), report.getHeader().getLLG(),
                report.getHeader().getWard(), report.getHeader().getCensusUnit());

        String query = "SELECT SUM(" + COLUMN_EIB061 + "), SUM(" + COLUMN_EIA086 + "), SUM(" + COLUMN_ENR115 +
                ") FROM " + TABLE_ANSWERS +
                " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() +
                "\" AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() +
                "\" AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

        logger.info("geoCodeFilter: " + geoCodeFilter);
        logger.info("Query: "+ query);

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
                data.add(Integer.toString(resultSet.getInt(2)));
                data.add(Integer.toString(resultSet.getInt(3)));
            } else {
                throw new InvalidResultSetException(this.getClass().getName() +  " : wrong result set");
            }
            return data;
        } catch (SQLException exception) {
            exception.printStackTrace();
            throw exception;
        } finally {
            handleQueryElements(statement, resultSet);
        }
    }

    private ArrayList<Target> generateTargetPopulation() throws Exception{
        ArrayList<String> data = fetchTargetPopulation();
        ArrayList<Target> targets = new ArrayList<>();
        targets.add(new Target("Children below 5 years", data.get(0)));
        targets.add(new Target("Children above 5 years", data.get(1)));
        targets.add(new Target("Children 0-14 years old", data.get(2)));
        return targets;
    }
}
