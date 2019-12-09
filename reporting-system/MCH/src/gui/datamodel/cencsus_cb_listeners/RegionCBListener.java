package gui.datamodel.cencsus_cb_listeners;

import gui.ReportCreatorController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;

public class RegionCBListener implements ChangeListener<Number> {
    ReportCreatorController parent;

    public RegionCBListener(ReportCreatorController parent) {
        this.parent = parent;
    }

    @Override
    public void changed(ObservableValue observableValue, Number value, Number newValue) {
        parent.provinceCB.getItems().removeAll(parent.creatorData.provinces);
        if ((Integer) newValue == -1) {
            return;
        }
        try {
            String region = (parent.regionCB.getItems().get((Integer) newValue)).toString();
            parent.creatorData.setProvinces(region);
            parent.provinceCB.getItems().addAll(parent.creatorData.provinces);
            parent.provinceCB.setDisable(false);
            parent.districtCB.setDisable(true);
            parent.llgCB.setDisable(true);
            parent.wardCB.setDisable(true);
            parent.censusCB.setDisable(true);
            parent.message.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            parent.logger.warning(e.getMessage());
            parent.message.setVisible(true);
            parent.message.setText("Failed to choose region: " + e.getMessage() +
                    "\n Try again in a minute.");
        }
    }
}
