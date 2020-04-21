package views.reports.generators;

import models.interfaces.Graph;
import views.reports.FileSupport;
import views.reports.generators.graph.StatisticsGraph;

import java.io.IOException;

public class GraphGenerator {
    public void generateChartPng(Graph graph, String path) throws IOException {
        StatisticsGraph chart = new StatisticsGraph(graph);
        FileSupport writer = new FileSupport();

        writer.saveAsPng(chart.getChart(), path);
    }
}
