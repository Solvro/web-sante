package sample;

import database.Datasource;
import database.reporting_period.Month;
import database.reporting_period.Year;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.objects.administration.*;
import models.reports.ReportType;
import views.reports.MdReport;

import java.util.ArrayList;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("sample.fxml"));
        primaryStage.setTitle("Hello World");
        primaryStage.setScene(new Scene(root, 300, 275));
        primaryStage.show();
    }


    public static void main(String[] args) {
        Datasource.openConnection();
        //launch(args);

        //Developement report display ToDo: Remove before release
//        Default:
//        ReportController reportController = new ReportController();
//        reportController.createReport(new Region("Momase", new ArrayList<>()),
//                new Province("Madang", "13"),
//                new District("Sumkar", "13", "05"),
//                new LLG("Sumgilbar Rular", "13", "05", "14"),
//                new Ward("Megiar", "13", "05", "14", "12"),
//                new CensusUnit("Megiar", "13", "05", "14", "12", "008"),
//                Year._2018, Month.MARCH, ReportType.VITAMIN_A_AND_DEWORMING);
        ReportController reportController = new ReportController();
        reportController.createReport(new Region("Momase", new ArrayList<>()),
                new Province("Madang", "13"),
                new District("Sumkar", "13", "05"),
                new LLG("Sumgilbar Rular", "13", "05", "14"),
                new Ward("Megiar", "13", "05", "14", "12"),
                new CensusUnit("Megiar", "13", "05", "14", "12", "008"),
                Year._2019, Month.JANUARY, ReportType.VITAMIN_A_AND_DEWORMING);
        //reportController.displayReport();

        //MdReport report = new MdReport();
        //System.out.println(reportController.toString());

        //String out = report.generate(reportController.toString());

        System.out.println(reportController.generateMarkdown());

        Datasource.closeConnection();
    }
}
