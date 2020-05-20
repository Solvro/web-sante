package database;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Stream;

public class PropertyLoader {
    private static final Properties properties = loadProperties();

    private static Properties loadProperties() {
        InputStream configStream = Datasource.class.getClassLoader().getResourceAsStream("config.properties");
        Properties properties = new Properties();

        System.setProperty("file.encoding", "UTF-8");

        try {
            assert configStream != null;
            properties.load(configStream);
        } catch (IOException e) {
            throw new VerifyError("No configuration file!");
        }
        return properties;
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
}
