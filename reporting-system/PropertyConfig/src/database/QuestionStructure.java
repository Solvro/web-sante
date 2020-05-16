package database;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;

class QuestionStructure extends Datasource {
   private HashMap<String, String> questions = null;
   private final String query = "SELECT CONCAT(sid, \"X\", gid, \"X\", qid), title FROM questions";

   public boolean isNotFilled() {
      return questions == null || questions.size() == 0;
   }

   void fetch() throws SQLException {
      questions = new HashMap<>();

      PreparedStatement stmt = connection.prepareStatement(query);
      ResultSet results = stmt.executeQuery();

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
