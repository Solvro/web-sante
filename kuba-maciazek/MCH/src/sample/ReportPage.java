package sample;

import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import reports.ReportInterface;

public class ReportPage extends Stage {
    Scene scene;
    VBox box;

    public ReportPage(ReportInterface report) {
        this.box = new VBox();
        this.scene = new Scene(box, 600, 600);
        setScene(scene);
    }

    public void display() {
        show();
    }
}
