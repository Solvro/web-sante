package database.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import database.reports.BaseReport;
import models.report_structure.Targets;

public class VitaminADewormingTargets extends SurveyDatasource implements Targets {
    BaseReport report;

    public VitaminADewormingTargets(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
