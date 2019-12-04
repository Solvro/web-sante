package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Datasource {
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static final String DB_NAME = "limesurvey";
    private static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/" + DB_NAME + "?serverTimezone=UTC";

    protected static Connection connection = null;

    private static final int DEFAULT_TIMEOUT = 10000;
    protected static final int LOGIN_TIMEOUT = DEFAULT_TIMEOUT;
    protected static final int CONNECT_TIMEOUT = DEFAULT_TIMEOUT;
    protected static final int SOCKET_TIMEOUT = DEFAULT_TIMEOUT;

    protected static final boolean ENABLE_AUTO_RECONNECT = false;
    protected static final int INITIAL_TIMEOUT = 2;
    protected static final int MAX_RECONNECTS = 5;

    protected static final boolean ENABLE_QUERY_TIMEOUTS = true;
    protected static final int QUERY_TIMEOUT = 10;

    public static final int QUERY_EXEC_TIMEOUT = 2000;
    public static final int QUERY_ERR_LIMIT = 5;

    public static boolean openConnection() {
        try {

            Properties properties = new Properties();
            properties.setProperty("user", USER);
            properties.setProperty("password", PASSWORD);
            properties.setProperty("loginTimeout", Integer.toString(LOGIN_TIMEOUT));   //login timeout [ms]
            DriverManager.setLoginTimeout(LOGIN_TIMEOUT);   //login timeout -> not sure above works with mysql [ms]
            properties.setProperty("connectTimeout", Integer.toString(CONNECT_TIMEOUT));    //server connecting timeout [ms]
            properties.setProperty("socketTimeout", Integer.toString(SOCKET_TIMEOUT));  //read operation timeout [ms] -> equal to connection.networkTimeout, might be because of localhost

            properties.setProperty("autoReconnect", Boolean.toString(ENABLE_AUTO_RECONNECT));  //automatically try to reconnect -> not recomended to use
            properties.setProperty("initialTimeout", Integer.toString(INITIAL_TIMEOUT));  //time bwtween reconnects [s]
            properties.setProperty("maxReconnects", Integer.toString(MAX_RECONNECTS));  //number of reconnect attempts

            properties.setProperty("enableQueryTimeouts", Boolean.toString(ENABLE_QUERY_TIMEOUTS));  //enable query timeouts set in statements [s]
            connection = DriverManager.getConnection(CONNECTION_STRING, properties);

//            connection = DriverManager.getConnection(CONNECTION_STRING, USER, PASSWORD);  //PREVIOUSLY
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
