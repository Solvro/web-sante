package views.reports;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.SnapshotParameters;
import javafx.scene.chart.BarChart;
import javafx.scene.image.WritableImage;
import org.apache.commons.io.FileUtils;

import javax.imageio.ImageIO;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import javafx.scene.layout.StackPane;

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

    public void copyResourcesToPath(String tempDirPath) throws IOException {
        String source = Paths.get(".", "src", "views", "reports", "resources")
                .toAbsolutePath().normalize().toString();
        String destination = Paths.get(tempDirPath, "resources").toString();


        FileUtils.copyFile(
                Paths.get(source, "NationalEmblem.png").toFile(),
                Paths.get(destination, "NationalEmblem.png").toFile());

        FileUtils.copyFile(
                Paths.get(source, "Github.styles.css").toFile(),
                Paths.get(destination, "styles.css").toFile());

        Files.write(
                Paths.get(destination, "styles.css"),
                Files.readAllBytes(Paths.get(source, "styles.css")),
                StandardOpenOption.APPEND);
    }
}
