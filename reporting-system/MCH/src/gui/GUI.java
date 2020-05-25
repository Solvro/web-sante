package gui;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class GUI extends Application {
    private static final String title = "Solvro Sante Reporting Generator";

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("report_creator.fxml"));
        primaryStage.setTitle(title);

        Image solvroLogo = new Image(getClass().getResourceAsStream("resources/Solvro.png"));
        primaryStage.getIcons().add(solvroLogo);
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

