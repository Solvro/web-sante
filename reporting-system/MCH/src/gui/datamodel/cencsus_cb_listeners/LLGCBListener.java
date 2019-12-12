package gui.datamodel.cencsus_cb_listeners;

import gui.ReportCreatorController;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import models.objects.administration.District;
import models.objects.administration.LLG;

public class LLGCBListener implements ChangeListener<Number> {
    ReportCreatorController parent;

    public LLGCBListener(ReportCreatorController parent) {
        this.parent = parent;
    }

    @Override
    public void changed(ObservableValue observableValue, Number value, Number newValue) {
        parent.wardCB.getItems().removeAll(parent.creatorData.wards);
        if ((Integer) newValue == -1) {
            return;
        }
        try {
            LLG llg = (LLG)(parent.llgCB.getItems().get((Integer) newValue));
            parent.creatorData.setWards(llg);
            parent.wardCB.getItems().addAll(parent.creatorData.wards);
            parent.provinceCB.setDisable(false);
            parent.districtCB.setDisable(false);
            parent.llgCB.setDisable(false);
            parent.wardCB.setDisable(false);
            parent.censusCB.setDisable(true);
            parent.message.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
            parent.logger.warning(e.getMessage());
            parent.message.setVisible(true);
            parent.message.setText("Failed to choose LLG: " + e.getMessage() +
                    "\n Try again in a minute.");
        }
    }
}
