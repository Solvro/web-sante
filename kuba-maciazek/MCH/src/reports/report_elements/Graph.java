package reports.report_elements;

import java.util.ArrayList;

public class Graph {
    String title;
    ArrayList<Series> series;

    public Graph(String title) {
        this.title = title;
        this.series = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<Series> getSeries() {
        return series;
    }

    public class Series {
        String name;
        double[] values;
        ArrayList<Double> aboveTarget;
        ArrayList<Double> belowTarget;

        public Series(String name, double[] values, ArrayList<Double> aboveTarget, ArrayList<Double> belowTarget) {
            this.name = name;
            this.values = values;
            this.aboveTarget = aboveTarget;
            this.belowTarget = belowTarget;
        }

        //ToDo: set values
        //ToDo: set above and below
        public Series(String name) {
            this(name, new double[12], new ArrayList<>(), new ArrayList<>());
        }
    }
}
