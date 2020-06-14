package database;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Stream;

public class PropertyLoader {
    private static final Properties properties = loadProperties();
    private static String uriSyntaxExceptionMessage = "Program was unable to read location of app";

    private static Properties loadProperties() {
        InputStream configStream = Datasource.class.getClassLoader().getResourceAsStream("config.properties");
        Properties properties = new Properties();

        System.setProperty("file.encoding", "UTF-8");

        try {
            assert configStream != null;
            properties.load(configStream);
            properties.setProperty("root-directory", getAppPath());
            properties.setProperty("user-home", getUserHomePath());
        } catch (IOException e) {
            throw new VerifyError("No configuration file!");
        }
        return properties;
    }

    private static String getUserHomePath() {
        String userHome = System.getenv("USERPROFILE");
        return Paths.get(userHome, "Desktop").toString();
    }

    public static Map<String, String> getProperties(Stream<Field> fields) {
        Map<String, String> propertyNames = new HashMap<>();

        fields.map(Field::getName)
        .forEach(fieldName -> {
            if (properties.containsKey(fieldName)) {
                propertyNames.put(fieldName, properties.getProperty(fieldName));
            } else {
                throw new NoSuchFieldError(fieldName + " property is not defined in configuration file.");
            }
        });
        return propertyNames;
    }

    public static String getProperty(String key) {
        if (properties.containsKey(key)) {
            return properties.getProperty(key);
        } else {
            throw new NoSuchFieldError(key + " property is not defined in configuration file.");
        }
    }

    private static String getAppPath() {
        URI appUri = null;
        try {
            appUri = PropertyLoader.class.getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .toURI();
        } catch (URISyntaxException uriSyntaxException) {
            Logger.getGlobal().warning(uriSyntaxExceptionMessage);
        }
        assert appUri != null;
        return appUri.getPath();
    }
}
