package gui;

import database.reporting_period.Month;
import database.reporting_period.Year;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.objects.administration.*;
import models.reports.ReportType;
import sample.ReportController;

import java.util.ArrayList;

public class GUI extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("report_creator.fxml"));
        primaryStage.setTitle("MCH");
        primaryStage.setScene(new Scene(root, 300, 450));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

