package database;

import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Logger;

public class DatabaseProperties {
    public static Properties getDatabaseProperties(Properties connectionProperties) {
        QuestionStructure questions = new QuestionStructure();
        questions.setTableName(connectionProperties.getProperty("db.questionsColumnName"));

        ColumnStructure columns = new ColumnStructure();
        columns.setSurveyName(connectionProperties.getProperty("db.surveyName"));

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
        while(Datasource.isReconnectionLeft() && (!questions.isFilled() || !columns.isFilled())) {
            try {
                if(!Datasource.reconnect()) {
                    continue;
                }
                questions.fetch();
                columns.fetchColumnIds();
            } catch (SQLException sqlException) {
                Logger.getGlobal().config(reportUnfilledException + sqlException.getSQLState());
            }
        }
        Datasource.closeConnection();
    }
}
