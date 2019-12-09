package gui.datamodel.cencsus_cb_listeners;

import gui.ReportCreatorController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import models.objects.administration.District;
import models.objects.administration.Province;

public class DistrictCBListener implements ChangeListener<Number> {
    ReportCreatorController parent;

    public DistrictCBListener(ReportCreatorController parent) {
        this.parent = parent;
    }

    @Override
    public void changed(ObservableValue observableValue, Number value, Number newValue) {
        parent.llgCB.getItems().removeAll(parent.creatorData.llgs);
        if ((Integer) newValue == -1) {
            return;
        }
        try {
            District district = (District) (parent.districtCB.getItems().get((Integer) newValue));
            parent.creatorData.setLLGs(district);
            parent.llgCB.getItems().addAll(parent.creatorData.llgs);
            parent.provinceCB.setDisable(false);
            parent.districtCB.setDisable(false);
            parent.llgCB.setDisable(false);
            parent.wardCB.setDisable(true);
            parent.censusCB.setDisable(true);
            parent.message.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            parent.logger.warning(e.getMessage());
            parent.message.setVisible(true);
            parent.message.setText("Failed to choose district: " + e.getMessage() +
                    "\n Try again in a minute.");
        }
    }
}
