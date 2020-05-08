package database;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

class QuestionStructure extends Datasource {
   private HashMap<String, String> questions = null;
   private String tableName;

   public boolean isFilled() {
      return questions != null;
   }

   public void setTableName(String tableName) {
      this.tableName = tableName;
   }

   void fetch() throws SQLException {
      questions = new HashMap<>();

      PreparedStatement query = connection.prepareStatement(
              "SELECT CONCAT(sid, \"X\", gid, \"X\", qid), title " +
                      "FROM limesurvey.?;");

      query.setString(1, tableName);
      ResultSet results = query.executeQuery();

      while (results.next()) {
         String columnId = results.getString(1);
         String columnName = results.getString(2);
         columnName = columnName.replace("IID", "IDD");

         questions.put(columnId, columnName);
      }
   }

   String getColumnName(String columnId) {
      if(questions.containsKey(columnId)) {
         return questions.get(columnId);
      } else {
         return columnId.toUpperCase();
      }
   }
}
