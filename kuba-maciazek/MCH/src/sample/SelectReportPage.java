package sample;

import database.AdministrationLevelModels.*;
import database.CensusDatasource;
import database.Datasource;
import database.Month;
import database.Year;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import reports.ReportInterface;
import reports.ReportType;

import java.sql.SQLException;
import java.util.ArrayList;

public class SelectReportPage extends GridPane {
    ArrayList<Province> provinces;
    ArrayList<District> districts;
    ArrayList<LLG> llgs;
    ArrayList<Ward> wards;
    ArrayList<CensusUnit> censusUnits;

    ArrayList<Year> years;
    ArrayList<Month> months;

    public SelectReportPage() {
        this.add(new Label("Raport on: "), 0, 0);
        ChoiceBox reportCategoryCB = new ChoiceBox();
        reportCategoryCB.getItems().addAll(ReportType.values());
        this.add(reportCategoryCB, 1, 0);

        this.add(new Label("LEVEL OF REPORTING"), 0, 2);

        this.add(new Label("Region: "), 0, 3);
        ChoiceBox regionCB = new ChoiceBox();
        ArrayList<Region> regions = CensusDatasource.queryRegions();
        regionCB.getItems().addAll(regions);
        this.add(regionCB, 1, 3);

        this.add(new Label("Province: "), 0, 4);
        ChoiceBox provinceCB = new ChoiceBox();
        provinces = new ArrayList<>();
        this.add(provinceCB, 1, 4);
        regionCB.getSelectionModel().selectedIndexProperty().addListener((observableValue, number, t1) -> {
            provinceCB.getItems().removeAll(provinces);
            try {
                provinces = CensusDatasource.queryProvincesByRegion((regionCB.getItems().get((Integer) t1)).toString());
                provinceCB.getItems().addAll(provinces);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        this.add(new Label("District: "), 0, 5);
        ChoiceBox districtCB = new ChoiceBox();
        districts = new ArrayList<>();
        this.add(districtCB, 1, 5);
        provinceCB.getSelectionModel().selectedIndexProperty().addListener((observableValue, number, t1) -> {
            districtCB.getItems().removeAll(districts);
            try {
                districts = CensusDatasource.queryDistrict(((Province)(provinceCB.getItems().get((Integer) t1))).getId());
                districtCB.getItems().addAll(districts);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        this.add(new Label("LLG: "), 0, 6);
        ChoiceBox llgCB = new ChoiceBox();
        llgs = new ArrayList<>();
        this.add(llgCB, 1, 6);
        districtCB.getSelectionModel().selectedIndexProperty().addListener((observableValue, number, t1) -> {
            llgCB.getItems().removeAll(llgs);
            try {
                llgs = CensusDatasource.queryLLG(((District)(districtCB.getItems().get((Integer) t1))).getProvinceCode(),
                        ((District)(districtCB.getItems().get((Integer) t1))).getDistrictCode());
                llgCB.getItems().addAll(llgs);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        this.add(new Label("Ward: "), 0, 7);
        ChoiceBox wardCB = new ChoiceBox();
        wards = new ArrayList<>();
        this.add(wardCB, 1, 7);
        llgCB.getSelectionModel().selectedIndexProperty().addListener((observableValue, number, t1) -> {
            wardCB.getItems().removeAll(wards);
            try {
                wards = CensusDatasource.queryWard(((LLG)(llgCB.getItems().get((Integer) t1))).getProvinceCode(),
                        ((LLG)(llgCB.getItems().get((Integer) t1))).getDistrictCode(),
                        ((LLG)(llgCB.getItems().get((Integer) t1))).getLlgCode());
                wardCB.getItems().addAll(wards);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        this.add(new Label("Census Unit: "), 0, 8);
        ChoiceBox censusCB = new ChoiceBox();
        censusUnits = new ArrayList<>();
        this.add(censusCB, 1, 8);
        wardCB.getSelectionModel().selectedIndexProperty().addListener((observableValue, number, t1) -> {
            censusCB.getItems().removeAll(censusUnits);
            try {
                censusUnits = CensusDatasource.queryCensusUnit(((Ward)wardCB.getItems().get((Integer) t1)).getProvinceCode(),
                        ((Ward)wardCB.getItems().get((Integer) t1)).getDistrictCode(),
                        ((Ward)wardCB.getItems().get((Integer) t1)).getLlgCode(),
                        ((Ward)wardCB.getItems().get((Integer) t1)).getWardCode());
                censusCB.getItems().addAll(censusUnits);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        });

        this.add(new Label("VIZUALIZATION"), 0, 9);
        this.add(new Label("Level of vizualization"), 0, 10);
        ChoiceBox vizualizationCB = new ChoiceBox();
        this.add(vizualizationCB, 1, 10);

        this.add(new Label("PERIOD"), 0, 11);
        this.add(new Label("Year: "), 0, 12);
        ChoiceBox yearCB = new ChoiceBox();
        yearCB.getItems().addAll(Year.values());
        /*years = new ArrayList<>();*/
        this.add(yearCB, 1, 12);
        this.add(new Label("Month: "), 0, 13);
        ChoiceBox monthCB = new ChoiceBox();
        monthCB.getItems().addAll(Month.values());
        /*months = new ArrayList<>();*/
        this.add(monthCB, 1, 13);

        Button getReportButton = new Button("GENERATE REPORT");
        this.add(getReportButton, 0, 14);
        getReportButton.setOnAction(event -> {
            System.out.println("GENERATE!");

            ReportInterface report = ((ReportType) reportCategoryCB.getSelectionModel().getSelectedItem()).getReport();
            System.out.println(((ReportType) reportCategoryCB.getSelectionModel().getSelectedItem()).toString());


            try {
                report.fillReport(((ReportType) reportCategoryCB.getSelectionModel().getSelectedItem()).toString(),
                        (Region) regionCB.getSelectionModel().getSelectedItem(),
                        (Province) provinceCB.getSelectionModel().getSelectedItem(),
                        (District) districtCB.getSelectionModel().getSelectedItem(),
                        (LLG) llgCB.getSelectionModel().getSelectedItem(),
                        (Ward) wardCB.getSelectionModel().getSelectedItem(),
                        (CensusUnit) censusCB.getSelectionModel().getSelectedItem(),
                        (Year) yearCB.getSelectionModel().getSelectedItem(),
                        (Month) monthCB.getSelectionModel().getSelectedItem());
            } catch (Exception e) {
                System.err.println("FAILED TO FILL THE REPORT!");
                e.printStackTrace();
            }

            System.err.println("Report: " + report.toString());

            //ReportPage reportPage = new ReportPage(report);
            //reportPage.display();
        });

    }
}
