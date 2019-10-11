package sample;

import database.*;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.Pair;
import models.ReportDataT1;

import java.lang.reflect.Array;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception{
        /*Parent root = FXMLLoader.load(getClass().getResource("sample.fxml"));
        primaryStage.setTitle("Hello World");
        primaryStage.setScene(new Scene(root, 300, 275));
        primaryStage.show();*/

        /*for (Month month: Month.values()) {
            System.out.println(month);
        }

        for (Year year: Year.values()) {
            System.out.println(year);
        }*/

        primaryStage.setScene(new Scene(new SelectReportPage(), 400, 400));
        primaryStage.show();
    }


    public static void main(String[] args) {
        Datasource.openConnection();

        /*try {
            ArrayList<ReportDataT1> reports = LimeSurveyDatasource.getRDImmMeaslesRubela(LimeSurveyDatasource.Year._2019,
                    LimeSurveyDatasource.Month.APRIL, "13.05.14.12.___", "C.__");
            for (ReportDataT1 report: reports) {
                System.out.println(report.getArea() + "; " + report.getHouseholds() + "; " + report.getPopulation() + "; " +
                        report.getMonth());
            }


        } catch (SQLException e) {
            e.printStackTrace();
        }*/

        launch(args);

        Datasource.closeConnection();
    }
}
