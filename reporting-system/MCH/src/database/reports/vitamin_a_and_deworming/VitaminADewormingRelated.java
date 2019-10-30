package database.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import database.reports.BaseReport;
import models.report_structure.Related;

public class VitaminADewormingRelated extends SurveyDatasource implements Related {
    BaseReport report;

    public VitaminADewormingRelated(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
