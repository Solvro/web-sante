package database.reports.vitamin_a_and_deworming;

import database.SurveyDatasource;
import database.reports.BaseReport;
import models.report_elements.GeneralStatistics;
import models.report_elements.TargetPopulation;
import models.report_structure.Statistics;

public class VitaminADewormingStatistics extends SurveyDatasource implements Statistics {
    BaseReport report;

    public VitaminADewormingStatistics(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement
}
