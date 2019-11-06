package models.objects.report_elements;

import java.util.ArrayList;

public class GraphSeries <T> {
    private String title;
    private ArrayList<T> values;

    public GraphSeries(String title, ArrayList<T> values) {
        this.title = title;
        this.values = values;
    }

    public GraphSeries(String title) {
        this(title, new ArrayList<>());
    }

    void setValue(T value) {
        values.add(value);
    }

    public String getTitle() {
        return title;
    }

    public ArrayList<T> getValues() {
        return values;
    }

    //ToDo: Remove before release

    @Override
    public String toString() {
        return "GraphSeries{" +
                "title='" + title + '\'' +
                ", values=" + values +
                '}';
    }
}
