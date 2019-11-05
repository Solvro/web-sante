package models.interfaces;

import models.objects.report_elements.GraphSeries;
import models.objects.report_elements.GraphTarget;

import java.util.ArrayList;

public interface Graph {
    String getTitle();
    ArrayList<GraphTarget> getTargets();
    ArrayList<GraphSeries> getSeries();
    ArrayList<String> getCategories();
}
