package database;

import java.sql.SQLException;
import java.sql.SQLTimeoutException;

public class DatabaseExceptionHandler {
    //ToDo: apply in ReportController
    public static int handleException(int counter, Exception exception) throws Exception {
        if (counter == 0) {
            throw exception;
        }
        if (exception instanceof SQLTimeoutException) {
            exception.printStackTrace();
            return --counter;
        } else if (exception instanceof SQLException) {
            exception.printStackTrace();
            try {
                Thread.sleep(Datasource.INITIAL_TIMEOUT*1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();   //Throw or not?
            }
            return --counter;
        } else {
            throw exception;
        }
    }
}
