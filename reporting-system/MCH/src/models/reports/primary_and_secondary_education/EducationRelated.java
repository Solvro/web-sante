package models.reports.primary_and_secondary_education;

import database.SurveyDatasource;
import models.interfaces.Related;
import models.objects.report_elements.SummaryList;
import models.reports.BaseReport;
import models.reports.ReportType;

import java.util.ArrayList;

public class EducationRelated extends SurveyDatasource implements Related {
    BaseReport report;
    ArrayList<SummaryList> lists;

    public EducationRelated(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement

    @Override
    public ArrayList<SummaryList> getRelatedLists() {
        return null;
    }

    @Override
    public ArrayList<ReportType> getRelatedReports() {
        return null;
    }

}
