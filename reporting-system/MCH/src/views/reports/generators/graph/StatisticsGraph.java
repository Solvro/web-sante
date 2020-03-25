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
    private Boolean isDouble = false;


    public StatisticsGraph(Graph graph) {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        chart = new BarChart<>(xAxis, yAxis);

        chart.setTitle(graph.getTitle());

        for (GraphSeries series : graph.getSeries()) {
            chart.getData().add(generateSeries(graph.getCategories(), series));
        }

        yAxis.setTickLabelFormatter(new StringConverter<Number>() {
            @Override
            public String toString(Number number) {
                if (isDouble) {
                    return (int) (number.doubleValue() * 100) + " %";
                } else {
                    return Integer.toString(number.intValue());
                }
            }

            @Override
            public Number fromString(String s) {
                return 0;
            }
        });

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

        if(values.get(0) instanceof Double) {
            isDouble = true;
        }
        chartSeries.setName(splitLongTittle(series.getTitle()));
        for (int i = 0; i < categories.size(); ++i) {
            if(values.size() <= i) {
                values.add(0);  // Values count is less than 12 months, so we fill with 0
            }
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

    private String splitLongTittle(String tittle) {
        StringBuilder newTittle = new StringBuilder();
        int countSequence = 0;
        for(int i = 0; i < tittle.length(); ++i) {
            if(countSequence <= 20 || tittle.charAt(i) != ' ') {
                newTittle.append(tittle.charAt(i));
                countSequence++;
            } else {
                newTittle.append("\n");
                countSequence = 0;
            }
        }
        return newTittle.toString();
    }
}
