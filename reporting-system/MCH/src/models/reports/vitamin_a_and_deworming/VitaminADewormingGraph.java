package models.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import models.interfaces.Graph;
import models.objects.report_elements.GraphSeries;
import models.objects.report_elements.GraphTarget;
import models.reports.BaseReport;

import java.util.ArrayList;

public class VitaminADewormingGraph extends SurveyDatasource implements Graph {
    BaseReport report;

    public VitaminADewormingGraph(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement

    @Override
    public String getTitle() {
        return null;
    }

    @Override
    public ArrayList<GraphTarget> getTargets() {
        return null;
    }

    @Override
    public ArrayList<GraphSeries> getSeries() {
        return null;
    }

    @Override
    public ArrayList<String> getCategories() {
        return null;
    }
}
