package models.reports.maternal_and_child_death_audit;

import database.SurveyDatasource;
import models.interfaces.Related;
import models.objects.report_elements.SummaryList;
import models.reports.BaseReport;
import models.reports.ReportType;

import java.util.ArrayList;

public class DeathAuditRelated extends SurveyDatasource implements Related {
    BaseReport report;
    ArrayList<SummaryList> lists;

    public DeathAuditRelated(BaseReport report) {
        this.report = report;
    }

    //ToDo: implement

    @Override
    public ArrayList<SummaryList> getRelatedLists() {
        return new ArrayList<>();
    }

    @Override
    public ArrayList<ReportType> getRelatedReports() {
        return new ArrayList<>();
    }


}

