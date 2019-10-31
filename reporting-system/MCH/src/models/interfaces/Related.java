package models.interfaces;

import models.objects.report_elements.SummaryList;
import models.reports.ReportType;

import java.util.ArrayList;

public interface Related {
    ArrayList<SummaryList> getRelatedLists();
    ArrayList<ReportType> getRelatedReports();
}
