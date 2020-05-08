package database;

import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Logger;

class ColumnStructure extends Datasource {
   private ArrayList<String> columns = null;
   private String surveyName;

   public boolean isFilled() {
      return columns != null;
   }

   public void setSurveyName(String surveyName) {
      this.surveyName = surveyName;
   }

   void fetchColumnIds() throws SQLException {
      columns = new ArrayList<>();

      PreparedStatement query = connection.prepareStatement("SELECT * FROM limesurvey.? LIMIT 0;");
      query.setString(1, surveyName);
      ResultSetMetaData metaData = query.executeQuery().getMetaData();

      for(int columnIdx = 1; columnIdx <= metaData.getColumnCount(); columnIdx++) {
         columns.add(metaData.getColumnLabel(columnIdx));
      }
   }

   ArrayList<String> getColumnIds() {
      return columns;
   }
}
