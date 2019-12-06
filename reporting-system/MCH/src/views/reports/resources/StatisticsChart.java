package views.reports.resources;

import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import models.interfaces.Graph;
import models.objects.report_elements.GraphSeries;

import java.util.ArrayList;

public class StatisticsChart {
    private BarChart<String,Number> chart;

    StatisticsChart(Graph graph) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        chart = new BarChart<>(xAxis, yAxis);

        chart.setTitle(graph.getTitle());
        xAxis.setLabel("Month");
        yAxis.setLabel("%");

        for (GraphSeries series : graph.getSeries()) {
            chart.getData().add(generateSeries(graph.getCategories(), series));
        }

        Scene scene = new Scene(chart, 640, 280);
    }

    BarChart<String, Number> getChart() {
        return chart;
    }

    private XYChart.Series generateSeries(ArrayList<String> categories, GraphSeries series) {
        XYChart.Series chartSeries = new XYChart.Series();
        ArrayList values = series.getValues();

        chartSeries.setName(series.getTitle());
        for (int i = 0; i < categories.size(); ++i) {
            Object value = values.get(i);
            //TODO: This will be removed in future version
            // as soon as to the limesurvey will be added default values
            if(value.toString().equals("NaN")) {
                chartSeries.getData().add(new XYChart.Data(categories.get(i), 0));
            } else {
                chartSeries.getData().add(new XYChart.Data(categories.get(i), values.get(i)));
            }
        }
        return chartSeries;
    }
}
