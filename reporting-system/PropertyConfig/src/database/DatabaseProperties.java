package database;

import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Logger;

public class DatabaseProperties {
    public static Properties getDatabaseProperties() {
        QuestionStructure questions = new QuestionStructure();
        ColumnStructure columns = new ColumnStructure();

        fetchSqlQueries(questions, columns);

        Properties properties = new Properties();
        for(String columnId: columns.getColumnIds()) {
            String columnName = "COLUMN_" + questions.getColumnName(columnId);
            properties.put(columnName, columnId);
        }
        return properties;
    }

    private static void fetchSqlQueries(QuestionStructure questions, ColumnStructure columns) {
        String reportUnfilledException = "Questions cannot be filled due to error: ";
        while(Datasource.isReconnectionLeft() && (questions.isNotFilled() || columns.isNotFilled())) {
            try {
                if(!Datasource.reconnect()) {
                    continue;
                }
                questions.fetch();
                columns.fetchColumnIds();
            } catch (SQLException sqlException) {
                Logger.getGlobal().info(reportUnfilledException + sqlException.getSQLState());
                Logger.getGlobal().info(sqlException.getMessage());
            }
        }
        Datasource.closeConnection();

        if (questions.isNotFilled() || columns.isNotFilled()) {
            throw new NotFilledError();
        }
    }
}
