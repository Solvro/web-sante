package views.reports.generators.graph;

import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.util.StringConverter;
import models.interfaces.Graph;
import models.objects.report_elements.GraphSeries;

import java.util.ArrayList;

public class StatisticsGraph {
    private BarChart<String,Number> chart;

    public StatisticsGraph(Graph graph) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        chart = new BarChart<>(xAxis, yAxis);

        chart.setTitle(graph.getTitle());
        yAxis.setTickLabelFormatter(new StringConverter<Number>() {
            @Override
            public String toString(Number number) {
                return (int)(number.doubleValue() * 100) + " %";
            }

            @Override
            public Number fromString(String s) {
                return 0;
            }
        });


        for (GraphSeries series : graph.getSeries()) {
            chart.getData().add(generateSeries(graph.getCategories(), series));
        }

        chart.setLegendSide(Side.RIGHT);

        Scene scene = new Scene(chart, 640, 280);

        scene.getStylesheets().add(getClass().getResource("GraphStyles.css").toExternalForm());
        chart.applyCss();
    }

    public BarChart<String, Number> getChart() {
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
