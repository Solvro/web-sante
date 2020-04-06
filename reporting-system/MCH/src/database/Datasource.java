package database;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.Arrays;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Stream;

public class Datasource {
    public static int MAX_RECONNECTS;
    public static int QUERY_EXEC_TIMEOUT;
    public static int QUERY_ERR_LIMIT;
    protected static int QUERY_TIMEOUT;
    public static int INITIAL_TIMEOUT;
    private static String CONNECTION_STRING;
    protected static Connection connection = null;

    public static void openConnection() throws SQLException {
        Properties properties = new Properties();
        Arrays.stream(new String[]{
                "user",
                "password",
                "loginTimeout",
                "connectTimeout",
                "socketTimeout",
                "autoReconnect",
                "initialTimeout",
                "maxReconnects",
                "enableQueryTimeouts",
                "useSSL",
        }).forEach(fieldName ->
            properties.setProperty(fieldName, PropertyLoader.getProperty(fieldName))
        );

        DriverManager.setLoginTimeout(Integer.parseInt(PropertyLoader.getProperty("loginTimeout")));
        connection = DriverManager.getConnection(CONNECTION_STRING, properties);
    }

    public static void closeConnection() throws SQLException {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        }
    }

    protected static void handleQueryElements(Statement statement, ResultSet resultSet) {
        try {
            if (statement != null) {
                statement.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (resultSet != null) {
                resultSet.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Stream<Field> getFieldsToFill() {
        String[] dontFillFields = new String[]{
            "CONNECTION_STRING",
            "INITIAL_TIMEOUT",
            "MAX_RECONNECTS",
            "connection",
        };

        return Arrays.stream(
                Datasource.class.getDeclaredFields()
        ).filter(field ->
                !Arrays.asList(dontFillFields).contains(field.getName())
        );
    }

    public static void fillFields(Map<String, String> fieldValues) {
        getFieldsToFill().forEach(field -> {
            String fieldValue = fieldValues.get(field.getName());

            try {
                if (int.class.isAssignableFrom(field.getType())) {
                    field.set(null, Integer.parseInt(fieldValue));
                } else if (String.class.isAssignableFrom(field.getType())) {
                    field.set(null, fieldValue);
                }
            } catch (IllegalAccessException ignore) { }
        });

        MAX_RECONNECTS = Integer.parseInt(PropertyLoader.getProperty("maxReconnects"));
        INITIAL_TIMEOUT = Integer.parseInt(PropertyLoader.getProperty("initialTimeout"));
        CONNECTION_STRING = String.format("jdbc:mysql://%s:%s/%s?serverTimezone=UTC",
                PropertyLoader.getProperty("db.host"),
                PropertyLoader.getProperty("db.port"),
                PropertyLoader.getProperty("db.name"));
    }
}
