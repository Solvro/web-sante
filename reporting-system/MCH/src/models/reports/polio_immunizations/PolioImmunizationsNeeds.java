package models.reports.polio_immunizations;

import database.SurveyDatasource;
import models.interfaces.Needs;
import models.objects.report_elements.Need;
import models.reports.BaseReport;
import models.reports.InvalidResultSetException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.logging.Logger;

public class PolioImmunizationsNeeds extends SurveyDatasource implements Needs {
   private Logger logger;
   private BaseReport report;
   private ArrayList<Need> needs;
   private static int graphSeriesCount = 4;
   private final String needsTitle = "Number of children who misses immunization with polio vaccinations: ";

   PolioImmunizationsNeeds(BaseReport report) throws InvalidResultSetException, SQLException {
      this.logger = Logger.getLogger(this.getClass().getName());
      this.report = report;
      this.needs = generateNeeds();
   }

   @Override
   public String getTitle() {
      return needsTitle;
   }

   @Override
   public String getGeneralTarget() {
      return null;
   }

   @Override
   public ArrayList<Need> getNeeds() {
      return this.needs;
   }

   private ArrayList<String> fetchNeeds() throws InvalidResultSetException, SQLException {
      String geoCodeFilter = getGeoCodeFilter(report.getHeader().getProvince(),
            report.getHeader().getDistrict(), report.getHeader().getLLG(),
            report.getHeader().getWard(), report.getHeader().getCensusUnit());

      String query = "SELECT SUM(" + COLUMN_ECC020 + "), " + //Children not given 1st dose OPV
            "SUM(" + COLUMN_ECC024 + "), " +    //Children not given 2nd dose OPV
            "SUM(" + COLUMN_ECC028 + "), " +    //Children not given 3rd dose OPV
            "SUM(" + COLUMN_ECC029 + ") " +     //Children not given IPV
            "FROM " + TABLE_ANSWERS +
            " WHERE " + COLUMN_IDD000 + " LIKE \"" + report.getHeader().getYear().getCode() + "\" " +
            "AND " + COLUMN_IDD001 + " LIKE \"" + report.getHeader().getMonth().getCode() + "\" " +
            "AND " + COLUMN_IDD002 + " LIKE \"" + geoCodeFilter + "\"";

      logger.info("geoCodeFilter: " + geoCodeFilter);
      logger.info("Query: "+ query);

      Statement statement = null;
      ResultSet results = null;

      try {
         statement = connection.createStatement();
         statement.setQueryTimeout(QUERY_TIMEOUT);
         results = statement.executeQuery(query);
         ArrayList<String> needs = new ArrayList<>();
         if (results.next()) {
            for(int seriesIdx = 1; seriesIdx <= graphSeriesCount; ++seriesIdx) {
               needs.add(Integer.toString(results.getInt(seriesIdx)));
            }
         } else {
            throw new InvalidResultSetException(this.getClass().getName() +" : Wrong result set");
         }
         return needs;
      } catch (SQLException exception) {
         exception.printStackTrace();
         throw exception;
      } finally {
         handleQueryElements(statement, results);
      }
   }

   private ArrayList<Need> generateNeeds() throws InvalidResultSetException, SQLException {
      final String needsLabelPattern = "Children missing %s dose of OPV: ";
      ArrayList<String> data = fetchNeeds();
      ArrayList<Need> needs = new ArrayList<>();

      Deque<String> labels = new ArrayDeque<>();
      for(String numerical: new String[]{"1st", "2nd", "3rd"}) {
         labels.push(String.format(needsLabelPattern, numerical));
      }
      labels.push("Children missing dose of IPV: ");

      for(String series: data) {
         needs.add(new Need(labels.pop(), series, "TARGET B: 0"));
      }
      return needs;
   }
}
