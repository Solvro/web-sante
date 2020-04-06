package sample;

import database.Datasource;
import database.PropertyLoader;
import database.reporting_period.Month;
import database.reporting_period.Year;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Builder;
import models.objects.administration.*;
import models.reports.ReportType;
import views.reports.ReportBuilder;

import java.sql.SQLException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Datasource.fillFields(PropertyLoader.getProperties(Datasource.getFieldsToFill()));
        try {
            Datasource.openConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        /*
        ReportController reportController = new ReportController();
        try {
            reportController.createReport(new Region("Momase", new ArrayList<>()),
                    new Province("Madang", "13"),
                    new District("Sumkar", "13", "05"),
                    new LLG("Sumgilbar Rular", "13", "05", "14"),
                    new Ward("Megiar", "13", "05", "14", "12"),
                    new CensusUnit("Megiar", "13", "05", "14", "12", "008"),
                    Year._2019, Month.JANUARY, ReportType.MATERNAL_AND_CHILD_DEATH_AUDIT);
            ReportBuilder builder = new ReportBuilder();
            builder.generate(reportController.report, "C:\\Users\\kokoc\\Desktop\\Report");
        } catch (Exception e) {
            e.printStackTrace();
        }
        reportController.displayReport();

     */
    }
}
