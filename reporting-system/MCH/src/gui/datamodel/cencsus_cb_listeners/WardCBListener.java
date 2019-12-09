package gui.datamodel.cencsus_cb_listeners;

import gui.ReportCreatorController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import models.objects.administration.LLG;
import models.objects.administration.Ward;

public class WardCBListener implements ChangeListener<Number> {
    ReportCreatorController parent;

    public WardCBListener(ReportCreatorController parent) {
        this.parent = parent;
    }

    @Override
    public void changed(ObservableValue observableValue, Number value, Number newValue) {
        parent.censusCB.getItems().removeAll(parent.creatorData.censusUnits);
        if ((Integer) newValue == -1) {
            return;
        }
        try {
            Ward ward = (Ward) (parent.wardCB.getItems().get((Integer) newValue));
            parent.creatorData.setCensusUnits(ward);
            parent.censusCB.getItems().addAll(parent.creatorData.censusUnits);
            parent.provinceCB.setDisable(false);
            parent.districtCB.setDisable(false);
            parent.llgCB.setDisable(false);
            parent.wardCB.setDisable(false);
            parent.censusCB.setDisable(false);
            parent.message.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            parent.logger.warning(e.getMessage());
            parent.message.setVisible(true);
            parent.message.setText("Failed to choose ward: " + e.getMessage() +
                    "\n Try again in a minute.");
        }
    }
}
