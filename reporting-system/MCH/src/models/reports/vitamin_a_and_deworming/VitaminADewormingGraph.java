package models.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import models.interfaces.Graph;
import models.reports.BaseReport;

public class VitaminADewormingGraph extends SurveyDatasource implements Graph {
    BaseReport report;

    public VitaminADewormingGraph(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
