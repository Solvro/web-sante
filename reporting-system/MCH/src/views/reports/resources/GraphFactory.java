package views.reports.resources;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import models.interfaces.Graph;
import views.reports.FileWriter;

public class GraphFactory {
    private Graph graph;
    private String path;

    public GraphFactory(Graph graph, String path) {
        this.graph = graph;
        this.path = path + "\\images\\Graph.png";
    }

    public void generateChartPng() {
        new JFXPanel();
        Platform.runLater(() -> {
            StatisticsChart chart = new StatisticsChart(this.graph);
            FileWriter writer = new FileWriter();

            writer.saveAsPng(chart.getChart(), path);
        });
    }

}
