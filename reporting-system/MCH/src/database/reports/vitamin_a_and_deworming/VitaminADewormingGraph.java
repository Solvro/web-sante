package database.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import database.reports.BaseReport;
import models.report_structure.Graph;

public class VitaminADewormingGraph extends SurveyDatasource implements Graph {
    BaseReport report;

    public VitaminADewormingGraph(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
