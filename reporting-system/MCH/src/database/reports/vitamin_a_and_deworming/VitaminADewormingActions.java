package database.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import database.reports.BaseReport;
import models.report_structure.Actions;

public class VitaminADewormingActions extends SurveyDatasource implements Actions {
    BaseReport report;

    public VitaminADewormingActions(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
