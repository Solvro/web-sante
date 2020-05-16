package database;

import com.mysql.cj.jdbc.exceptions.CommunicationsException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.util.Properties;
import java.util.logging.Logger;

public class Datasource {
   static Connection connection = null;
   static Properties connectionProperties;
   static Properties databaseProperties;
   private static int reconnectsLeft;
   private static int reconnectionSleepTime;

   static void openConnection() throws SQLException {
      String connection_string = String.format(
            "jdbc:mysql://%s:%s/%s?serverTimezone=UTC&useUnicode=true&characterEncoding=big5",
            databaseProperties.get("host"),
            databaseProperties.get("port"),
            databaseProperties.get("name")
            );
      connection = DriverManager.getConnection(connection_string, connectionProperties);
   }

   static boolean reconnect() throws SQLException {
      String communicationExceptionMessage = "Failed to connect with server. Trying to reconnect\n";
      String noAccessState = "28000";
      String noAccessError = "Wrong username or password";
      if (reconnectsLeft <= 0) {
         throw new IllegalAccessError("No more reconnect attempts left");
      } else {
         reconnectsLeft--;
      }

      try {
         closeConnection();
         Datasource.openConnection();
         Logger.getGlobal().info("Successfully connected\n");
         return true;
      } catch (CommunicationsException | SQLTimeoutException sqlException) {
         Logger.getGlobal().info(communicationExceptionMessage);
         try {
            Thread.sleep(reconnectionSleepTime);
         } catch (InterruptedException ignore) {}
      } catch (SQLException sqlException) {
         if (noAccessState.equals(sqlException.getSQLState())) {
            closeConnection();
            throw new IllegalAccessError(noAccessError);
         } else {
            throw sqlException;
         }
      }
      return false;
   }

   static void closeConnection() {
      try {
         if (connection != null && !connection.isClosed()) {
            connection.close();
         }
      } catch (SQLException unableToCloseConnectionError) {
         Logger.getGlobal().info(
                 unableToCloseConnectionError.getMessage());
      }
   }

   public static boolean isReconnectionLeft() {
      return reconnectsLeft > 0;
   }

   public static void setConnectionProperties(Properties properties) {
      reconnectsLeft = Integer.parseInt(properties.getProperty("maxReconnects"));
      reconnectionSleepTime = Integer.parseInt(properties.getProperty("reconnectionSleepTime"));

      connectionProperties = new Properties();
      properties.stringPropertyNames().stream()
              .filter(propertyName -> propertyName.matches("^dbc\\..*"))
              .forEach(propertyName -> connectionProperties.put(
                      propertyName.replace("dbc.", ""),
                      properties.getProperty(propertyName)
              ));

      databaseProperties = new Properties();
      properties.stringPropertyNames().stream()
              .filter(propertyName -> propertyName.matches("^db\\..*"))
              .forEach(propertyName -> databaseProperties.put(
                      propertyName.replace("db.", ""),
                      properties.getProperty(propertyName)
              ));
   }
}
