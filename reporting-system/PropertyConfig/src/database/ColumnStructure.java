package database;

import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;

class ColumnStructure extends Datasource {
   private ArrayList<String> columns = null;
   private final String query = "SELECT * FROM survey_841669 LIMIT 0;";

   public boolean isNotFilled() {
      return columns == null || columns.size() == 0;
   }

   void fetchColumnIds() throws SQLException {
      columns = new ArrayList<>();

      PreparedStatement stmt = connection.prepareStatement(query);
      ResultSetMetaData metaData = stmt.executeQuery().getMetaData();

      for(int columnIdx = 1; columnIdx <= metaData.getColumnCount(); columnIdx++) {
         columns.add(metaData.getColumnLabel(columnIdx));
      }
   }

   ArrayList<String> getColumnIds() {
      return columns;
   }
}
