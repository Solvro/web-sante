package database;

import java.sql.*;
import java.util.Properties;

public class Datasource {
    public static final int INITIAL_TIMEOUT = 2;
    public static final int MAX_RECONNECTS = 5;
    public static final int QUERY_EXEC_TIMEOUT = 2000;
    public static final int QUERY_ERR_LIMIT = 5;
    protected static final boolean ENABLE_AUTO_RECONNECT = false;
    protected static final boolean ENABLE_QUERY_TIMEOUTS = true;
    protected static final int QUERY_TIMEOUT = 10;
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final String DB_NAME = "limesurvey";
    private static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/" + DB_NAME + "?serverTimezone=UTC";
    private static final int DEFAULT_TIMEOUT = 10000;
    protected static final int LOGIN_TIMEOUT = DEFAULT_TIMEOUT;
    protected static final int CONNECT_TIMEOUT = DEFAULT_TIMEOUT;
    protected static final int SOCKET_TIMEOUT = DEFAULT_TIMEOUT;
    protected static Connection connection = null;

    public static void openConnection() throws SQLException {
        Properties properties = new Properties();
        properties.setProperty("user", USER);
        properties.setProperty("password", PASSWORD);
        properties.setProperty("loginTimeout", Integer.toString(LOGIN_TIMEOUT));
        DriverManager.setLoginTimeout(LOGIN_TIMEOUT);
        properties.setProperty("connectTimeout", Integer.toString(CONNECT_TIMEOUT));
        properties.setProperty("socketTimeout", Integer.toString(SOCKET_TIMEOUT));

        properties.setProperty("autoReconnect", Boolean.toString(ENABLE_AUTO_RECONNECT));
        properties.setProperty("initialTimeout", Integer.toString(INITIAL_TIMEOUT));
        properties.setProperty("maxReconnects", Integer.toString(MAX_RECONNECTS));

        properties.setProperty("enableQueryTimeouts", Boolean.toString(ENABLE_QUERY_TIMEOUTS));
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
}
