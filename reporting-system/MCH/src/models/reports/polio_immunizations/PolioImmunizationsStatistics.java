package models.reports.polio_immunizations;

import models.objects.report_elements.Target;
import models.reports.BaseReport;
import models.reports.BaseStatistics;
import models.reports.InvalidResultSetException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;
import java.util.stream.IntStream;

public class PolioImmunizationsStatistics extends BaseStatistics {
   private Logger logger;
   private ArrayList<Target> targetPopulation;
   private static int statisticsCount = 3;

   PolioImmunizationsStatistics(BaseReport report) throws SQLException, InvalidResultSetException, Exception {
      super(report);
      this.logger = Logger.getLogger(this.getClass().getName());
      this.targetPopulation = generateTargetPopulation();
   }

   @Override
   public ArrayList<Target> getTargetPopulation() {
      return targetPopulation;
   }

   private ArrayList<String> fetchTargetPopulation() throws SQLException, InvalidResultSetException {
      String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
            report.getHeader().getDistrict(), report.getHeader().getLLG(),
            report.getHeader().getWard(), report.getHeader().getCensusUnit());

      String query = "SELECT SUM(" + COLUMN_ECC018 + "), " + //Children older than 1 month
            "SUM(" + COLUMN_ECC022 + "), " +     //Children older than 2 months
            "SUM(" + COLUMN_ECC026 +") " +      //Children older than 3 months
            "FROM " + TABLE_ANSWERS +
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
         resultSet = statement.executeQuery(query);
         ArrayList<String> data = new ArrayList<>();
         if (resultSet.next()) {
            for(int statisticsIdx = 1; statisticsIdx <= statisticsCount; statisticsIdx++ ) {
               data.add(Integer.toString(resultSet.getInt(statisticsIdx)));
            }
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

   private ArrayList<Target> generateTargetPopulation() throws SQLException, InvalidResultSetException {
      final String targetTitlePattern = "Children older than %d month";
      ArrayList<String> data = fetchTargetPopulation();
      ArrayList<Target> targets = new ArrayList<>();

      IntStream.range(0, statisticsCount)
            .forEach(statisticsIter -> targets.add(
                  new Target(
                        String.format(targetTitlePattern, statisticsIter + 1),
                        data.get(statisticsIter)
                  )
                  )
            );
      return targets;
   }
}
