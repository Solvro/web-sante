package views.reports;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import org.apache.commons.io.FileUtils;

import javax.imageio.ImageIO;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

import javafx.scene.layout.StackPane;
import sample.ReportController;

public class FileSupport {
    public void saveAsPng(StackPane chart, String path) throws IOException {
        WritableImage image = chart.snapshot(new SnapshotParameters(), null);
        File file = new File(path);
        ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
    }

    public void printToFile(String text, String path) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(path));
        writer.write(text);
        writer.close();
    }

    public String getFileName(String title) {
        return title.toLowerCase()
                .replace(" ", "_")
                .replace(".", "_")
                .replace(":", "_");
    }

    public void copyResourcesToPath() throws IOException {
        String destination = ReportController.temporaryDirectoryResourcesPath;

        Files.copy(
                getClass().getResourceAsStream("resources/NationalEmblem.png"),
                Paths.get(destination, "NationalEmblem.png"),
                StandardCopyOption.REPLACE_EXISTING);

        Files.copy(
                getClass().getResourceAsStream("resources/Github.styles.css"),
                Paths.get(destination, "styles.css"),
                StandardCopyOption.REPLACE_EXISTING);

        Files.write(
                Paths.get(destination, "styles.css"),
                getClass().getResourceAsStream("resources/styles.css").readAllBytes(),
                StandardOpenOption.APPEND);
    }
}
