import java.io.*;
import java.util.Properties;

class PropertyWriter {
   final String[] expectedPropertyList = {
        "dbc.user",
        "dbc.password",
        "maxReconnects",
        "db.host",
        "db.port",
        "db.name",
        "db.surveyName",
        "db.questionsColumnName",
        "db.configFilename",
        "root-directory",
   };


   void addProperties(Properties properties, String path) {
      try (OutputStream outputStream = new FileOutputStream(path)){
         properties.store(outputStream, null);
      } catch (IOException e) {
         e.printStackTrace();
      }
   }

   Properties readProperties() throws ClassNotFoundException {
      InputStream resourceStream = this.getClass().getResourceAsStream("config.properties");
      Properties configProperties = new Properties();
      try {
         configProperties.load(resourceStream);
      } catch (IOException e) {
         throw new NoClassDefFoundError("No config file");
      }
      validatePropertyList(configProperties);

      return configProperties;
   }

   private void validatePropertyList(Properties properties) throws ClassNotFoundException {
      for (String expectedProperty : expectedPropertyList) {
         if (!properties.containsKey(expectedProperty)) {
            throw new ClassNotFoundException(
                    String.format(
                            "Property \"%s\" not found in properties file",
                            expectedProperty
                    )
            );
         }
      }
   }
}
