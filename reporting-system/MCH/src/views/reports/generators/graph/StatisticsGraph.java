package views.reports.generators.graph;

import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.util.Pair;
import models.interfaces.Graph;
import models.objects.report_elements.GraphSeries;
import models.objects.report_elements.GraphTarget;

import java.util.ArrayList;
import java.util.stream.IntStream;

public class StatisticsGraph {
   private Graph graph;
   private Boolean isSeriesDouble;
   private String styles;

   public StatisticsGraph(Graph graph) {
      this.graph = graph;
      styles = getClass().getResource("GraphStyles.css").toExternalForm();
   }

   public StackPane getChart() {
      StackPane pane = new StackPane(
            generateBarChart()
      );
      if(!graph.getTargets().isEmpty()) {
         pane.getChildren().add(generateLineChart());
      }

      new Scene(pane, 600, 345);
      return pane;
   }

   private BarChart<String, Number> generateBarChart() {
      BarChart<String, Number> chart = new BarChart<>(new CategoryAxis(), createYAxis());
      for (GraphSeries series : graph.getSeries()) {
         chart.getData().addAll(
               generateSeries(
                     graph.getCategories(),
                     series
               )
         );
      }

      chart.setCategoryGap(1);
      chart.setBarGap(5);
      configureOverlayChart(chart);
      return chart;
   }

   private LineChart<String, Number> generateLineChart() {
      LineChart<String, Number> chart = new LineChart<>(new CategoryAxis(), createYAxis());

      chart.getStyleClass().add("line-chart");
      chart.setAnimated(false);
      chart.setCreateSymbols(false);
      chart.setAlternativeRowFillVisible(false);
      chart.setAlternativeColumnFillVisible(false);
      chart.setHorizontalGridLinesVisible(false);
      chart.setVerticalGridLinesVisible(false);
      chart.getXAxis().setVisible(false);
      chart.getYAxis().setVisible(false);

      chart.getStylesheets().addAll(styles);
      chart.applyCss();

      for (GraphTarget target : graph.getTargets()) {
         XYChart.Series<String, Number> series = new XYChart.Series<>();

         String value = Math.round((Double)target.getValue() * 100) + "%";
         String above = (target.isAbove() ? "or above" : "or below");

         series.setName(String.format(
               "%s: %s, (%s)",
               target.getTitle(),
               value,
               above
         ));

         for (String month : graph.getCategories()) {
            series.getData().add(
                  new XYChart.Data<String, Number>(
                        month.substring(0, 3),
                        (Number) target.getValue()
                  ));
         }
         chart.getData().add(series);
      }

      chart.getStyleClass().add("line");
      configureOverlayChart(chart);
      return chart;
   }

   private void configureOverlayChart(XYChart<String, Number> chart) {
      chart.setTitle(graph.getTitle());
      chart.setLegendSide(Side.RIGHT);

      // Foreach legend item set wrapping text feature
      for (Node node: chart.lookupAll(".chart-legend-item")) {
         if (node instanceof Label) {
            node.setManaged(true);
            ((Label) node).setWrapText(true);
            ((Label) node).setPrefWidth(150);
         }
      }
      if (isSeriesDouble) {
         NumberAxis yAxis = (NumberAxis)chart.getYAxis();
         yAxis.setAutoRanging(false);
         yAxis.setLowerBound(0.0);
         yAxis.setUpperBound(1.0);
         yAxis.setTickUnit(0.2);
      }

      chart.getStylesheets().addAll(styles);
      chart.applyCss();
   }

   private NumberAxis createYAxis() {
      NumberAxis yAxis = new NumberAxis();

      yAxis.setTickLabelFormatter(new NumberAxis.DefaultFormatter(yAxis) {
         @Override
         public String toString(Number number) {
            if (isSeriesDouble) {
               return (int) (number.doubleValue() * 100) + " %";
            } else {
                if (number.doubleValue() - number.intValue() == 0) {
                    return Integer.toString(number.intValue());
                } else {
                    return "";
                }
            }
         }
      });

      return yAxis;
   }


   private XYChart.Series generateSeries(ArrayList<String> months, GraphSeries series) {
      XYChart.Series chartSeries = new XYChart.Series();

      chartSeries.setName(series.getTitle());
      IntStream.range(0, months.size())
            .mapToObj(categoryIndex -> {
               if (categoryIndex >= series.getValues().size()) {
                  series.getValues().add(isSeriesDouble? 0. : 0);
               } else {
                  isSeriesDouble = series.getValues().get(categoryIndex) instanceof Double;
               }
               String month = months.get(categoryIndex).substring(0, 3);
               return new Pair<>(month, series.getValues().get(categoryIndex));
            }).forEach(column -> {
               boolean isSeriesNaN = isSeriesDouble && ((Double) column.getValue()).isNaN();

               chartSeries.getData().addAll(
                     new XYChart.Data(
                           column.getKey(),
                           isSeriesNaN  ? 0.0 : column.getValue()
                     )
               );
            });
      return chartSeries;
    }
}
