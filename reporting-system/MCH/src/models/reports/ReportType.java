package models.reports;

import models.interfaces.Report;
import models.reports.newbon_care_postnatal_care_and_care_seeking.ReportNewbornCarePostnatalAndSeeking;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;

public enum ReportType {
    NEWBORN_CARE_POSTNATAL_CARE_AND_CARE_SEEKING("Newborn care: postnatal care & care-seeking", new ReportNewbornCarePostnatalAndSeeking()),
    VITAMIN_A_AND_DEWORMING ("Vitamin A and deworming", new ReportVitaminADeworming());

    String title;
    Report report;

    ReportType(String title, Report report) {
        this.title = title;
        this.report = report;
    }

    public Report getReport() {
        return report;
    }

    @Override
    public String toString() {
        return title;
    }
}
