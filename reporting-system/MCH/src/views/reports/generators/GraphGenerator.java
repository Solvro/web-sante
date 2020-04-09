package views.reports.generators;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import models.interfaces.Graph;
import views.reports.FileSupport;
import views.reports.generators.graph.StatisticsGraph;

import java.io.IOException;

public class GraphGenerator {
    private Graph graph;
    private String path;
    private String unableToSavePng = "App is unable to save graph png";

    public void generateChartPng(Graph graph, String path) {
        this.graph = graph;
        this.path = path;

        new JFXPanel();
        Platform.runLater(() -> {
            StatisticsGraph chart = new StatisticsGraph(this.graph);
            FileSupport writer = new FileSupport();

            try {
                writer.saveAsPng(chart.getChart(), this.path);
            } catch (IOException e) {
                throw new UnknownError(unableToSavePng);
            }
        });
    }

}
