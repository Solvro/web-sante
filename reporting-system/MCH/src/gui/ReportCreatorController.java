package gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import gui.datamodel.*;

import java.util.logging.Logger;

public class ReportCreatorController {
    @FXML
    private ChoiceBox categoryCB;
    @FXML
    private ChoiceBox regionCB;
    @FXML
    private ChoiceBox provinceCB;
    @FXML
    private ChoiceBox districtCB;
    @FXML
    private ChoiceBox llgCB;
    @FXML
    private ChoiceBox wardCB;
    @FXML
    private ChoiceBox censusCB;
    @FXML
    private ChoiceBox yearCB;
    @FXML
    private ChoiceBox monthCB;
    @FXML
    private Button generateButton;
    @FXML
    private Label message;

    protected Logger logger;
    private ReportCreatorData creatorData;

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

        try {
            this.creatorData.setRegions();
            regionCB.getItems().addAll(this.creatorData.regions);
        } catch (Exception e) {                    //Should i try to restart program in this case? -> first list querying
            e.printStackTrace();
            logger.warning(e.getMessage());
            message.setVisible(true);
            message.setText("Failed to connect with database: " + e.getMessage() +
                    "\n Restart program in a few minutes.");
            regionCB.setDisable(true);
        }
    }

    @FXML
    protected void createReport() {
        message.setVisible(true);
        message.setText("Generate...");
    }

}
