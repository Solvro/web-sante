package gui.datamodel.cencsus_cb_listeners;

import gui.ReportCreatorController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import models.objects.administration.Province;

public class ProvinceCBListener  implements ChangeListener<Number> {
    ReportCreatorController parent;

    public ProvinceCBListener(ReportCreatorController parent) {
        this.parent = parent;
    }

    @Override
    public void changed(ObservableValue observableValue, Number value, Number newValue) {
        parent.districtCB.getItems().removeAll(parent.creatorData.districts);
        if ((Integer) newValue == -1) {
            return;
        }
        try {
            Province provnice = (Province)(parent.provinceCB.getItems().get((Integer) newValue));
            parent.creatorData.setDistricts(provnice);
            parent.districtCB.getItems().addAll(parent.creatorData.districts);
            parent.provinceCB.setDisable(false);
            parent.districtCB.setDisable(false);
            parent.llgCB.setDisable(true);
            parent.wardCB.setDisable(true);
            parent.censusCB.setDisable(true);
            parent.message.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            parent.logger.warning(e.getMessage());
            parent.message.setVisible(true);
            parent.message.setText("Failed to choose province: " + e.getMessage() +
                    "\n Try again in a minute.");
        }
    }
}
