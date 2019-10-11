package database;

import java.nio.channels.ConnectionPendingException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Datasource {
    public static final String USER = "root";
    public static final String PASSWORD = "";

    public static final String DB_NAME = "limesurvey";
    public static final String CONNECTION_STRING = "jdbc:mysql://localhost:3306/" + DB_NAME + "?serverTimezone=UTC";

    //ToDo: switch to protected
    public static Connection connection = null;

    public static boolean openConnection() {
        try {
            connection = DriverManager.getConnection(CONNECTION_STRING, USER, PASSWORD);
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
