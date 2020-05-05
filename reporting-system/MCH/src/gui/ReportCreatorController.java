package gui;

import database.CensusDatasource;
import database.Datasource;
import database.PropertyLoader;
import database.SurveyDatasource;
import database.reporting_period.Month;
import database.reporting_period.Year;
import gui.datamodel.ReportCreatorData;
import gui.datamodel.cencsus_cb_listeners.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import models.objects.administration.*;
import models.reports.ReportType;
import sample.ReportController;

import java.io.File;
import java.util.logging.Logger;

public class ReportCreatorController {
    @FXML
    public ChoiceBox categoryCB;
    @FXML
    public ChoiceBox regionCB;
    @FXML
    public ChoiceBox provinceCB;
    @FXML
    public ChoiceBox districtCB;
    @FXML
    public ChoiceBox llgCB;
    @FXML
    public ChoiceBox wardCB;
    @FXML
    public ChoiceBox censusCB;
    @FXML
    public ChoiceBox yearCB;
    @FXML
    public ChoiceBox monthCB;
    @FXML
    public TextField destinationDirectoryInput;
    @FXML
    public ImageView directoryChooseButton;
    @FXML
    public Button generateButton;
    @FXML
    public Label message;

    public Logger logger;
    public ReportCreatorData creatorData;

    public ReportCreatorController() {
        this.logger = Logger.getLogger(this.getClass().getName());
        logger.info("Report creator controller: constructor()");
        this.creatorData = new ReportCreatorData();
    }

    public void initialize() {
        logger.info("Report creator controller: initialize()");

        categoryCB.getItems().addAll(this.creatorData.categories);
        yearCB.getItems().addAll(this.creatorData.years);
        monthCB.getItems().addAll(this.creatorData.months);

        message.setVisible(false);

        provinceCB.setDisable(true);
        districtCB.setDisable(true);
        llgCB.setDisable(true);
        wardCB.setDisable(true);
        censusCB.setDisable(true);

        setupConfig();

        try {
            this.creatorData.setRegions();
            regionCB.getItems().addAll(this.creatorData.regions);
        } catch (Exception e) {
            e.printStackTrace();
            logger.warning(e.getMessage());
            message.setVisible(true);
            message.setText("Failed to connect with database: " + e.getMessage() +
                    "\n Restart program in a few minutes.");
            regionCB.setDisable(true);
            return;
        }

        regionCB.getSelectionModel().selectedIndexProperty().addListener(new RegionCBListener(this));
        provinceCB.getSelectionModel().selectedIndexProperty().addListener(new ProvinceCBListener(this));
        districtCB.getSelectionModel().selectedIndexProperty().addListener(new DistrictCBListener(this));
        llgCB.getSelectionModel().selectedIndexProperty().addListener(new LLGCBListener(this));
        wardCB.getSelectionModel().selectedIndexProperty().addListener(new WardCBListener(this));

        destinationDirectoryInput.setText(PropertyLoader.getProperty("user-home"));
    }

    @FXML
    protected void createReport() {
        if (allSelected()) {
            try {
                ReportController reportController = new ReportController();
                reportController.createReportToFile(
                        (Region) regionCB.getSelectionModel().getSelectedItem(),
                        (Province) provinceCB.getSelectionModel().getSelectedItem(),
                        (District) districtCB.getSelectionModel().getSelectedItem(),
                        (LLG) llgCB.getSelectionModel().getSelectedItem(),
                        (Ward) wardCB.getSelectionModel().getSelectedItem(),
                        (CensusUnit) censusCB.getSelectionModel().getSelectedItem(),
                        (Year) yearCB.getSelectionModel().getSelectedItem(),
                        (Month) monthCB.getSelectionModel().getSelectedItem(),
                        (ReportType) categoryCB.getSelectionModel().getSelectedItem(),
                        destinationDirectoryInput.getText()
                );

                reportController.generateMarkdown();
                Alert createdAlert = new Alert(Alert.AlertType.INFORMATION);
                createdAlert.setTitle("Report created!");
                createdAlert.setHeaderText(null);
                createdAlert.setContentText("Report was successfully created!");

                createdAlert.showAndWait();
            } catch (Exception e) {
                e.printStackTrace();
                message.setVisible(true);
                message.setText("Failed to create report: " + e.getMessage());
            }
        } else {
            message.setVisible(true);
            message.setText("Select all properties first!");
        }
    }

    private boolean allSelected() {
        return !(categoryCB.getSelectionModel().isEmpty() || regionCB.getSelectionModel().isEmpty()
            || provinceCB.getSelectionModel().isEmpty() || districtCB.getSelectionModel().isEmpty()
            || llgCB.getSelectionModel().isEmpty() || wardCB.getSelectionModel().isEmpty()
            || censusCB.getSelectionModel().isEmpty() || yearCB.getSelectionModel().isEmpty()
            || monthCB.getSelectionModel().isEmpty());
    }

    private void setupConfig() {
        Datasource.fillFields(PropertyLoader.getProperties(Datasource.getFieldsToFill()));
        SurveyDatasource.fillFields(PropertyLoader.getProperties(SurveyDatasource.getFieldsToFill()));
        CensusDatasource.fillFields(PropertyLoader.getProperties(CensusDatasource.getFieldsToFill()));
    }

    @FXML
    public void chooseDirectory() {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Get destination of report");
        directoryChooser.setInitialDirectory(new File(destinationDirectoryInput.getText()));

        directoryChooseButton.setDisable(true);
        try {
           destinationDirectoryInput.setText(
              directoryChooser.showDialog(new Stage()).getPath());
        } catch (NullPointerException pathNotChosen) {
           Logger.getGlobal().info("Empty directory input!");
        }

        directoryChooseButton.setDisable(false);
    }
}
