package database.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import database.reports.BaseReport;
import models.report_structure.Needs;

public class VitaminADewormingNeeds extends SurveyDatasource implements Needs {
    BaseReport report;

    public VitaminADewormingNeeds(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
