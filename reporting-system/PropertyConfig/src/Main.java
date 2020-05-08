import database.DatabaseProperties;
import database.Datasource;

import java.nio.file.Paths;
import java.util.Objects;
import java.util.Properties;
import java.util.logging.Logger;

public class Main {
   public static void main(String[] args) {
      PropertyWriter propertyWriter = new PropertyWriter();
      Properties properties;
      try {
         properties = propertyWriter.readProperties();
      } catch (ClassNotFoundException propertyException) {
         Logger.getGlobal().info("Wrong property set. " + propertyException.getMessage());
         return;
      }
      String rootDirectory = properties.getProperty("root-directory");
      Datasource.setConnectionProperties(properties);

      String databasePropertyFilename = properties.get("db.configFilename").toString() + ".properties";
      String databasePropertyPath = Paths.get(rootDirectory, databasePropertyFilename).toString();

      propertyWriter.addProperties(
              Objects.requireNonNull(DatabaseProperties.getDatabaseProperties(properties)),
              databasePropertyPath
      );
      Logger.getGlobal().info("Filled successfully!");
   }
}
