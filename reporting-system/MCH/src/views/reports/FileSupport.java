package views.reports;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.SnapshotParameters;
import javafx.scene.chart.BarChart;
import javafx.scene.image.WritableImage;

import javax.imageio.ImageIO;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.scene.layout.StackPane;
import org.apache.commons.io.FileUtils;

public class FileSupport {
    public void saveAsPng(StackPane chart, String path) {
        WritableImage image = chart.snapshot(new SnapshotParameters(), null);
        File file = new File(path);
        try {
            ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void printToFile(String text, String path) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(text);
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getFileName(String title) {
        return title.toLowerCase()
                .replace(" ", "_")
                .replace(".", "_")
                .replace(":", "_");
    }

    public void copyResourcesToPath(String path) {
        String source = Paths.get(".\\src\\views\\reports\\resources")
                .toAbsolutePath().normalize().toString();
        String destination = path + "\\resources";

        File sourceFile = new File(source);
        File destinationFile = new File(destination);

        try {
            FileUtils.copyDirectory(sourceFile, destinationFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
