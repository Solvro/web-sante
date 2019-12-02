package models.reports;

import models.interfaces.Report;
import models.reports.maternal_and_child_death_audit.ReportDeathAudit;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;

public enum ReportType {
    MATERNAL_AND_CHILD_DEATH_AUDIT ("Maternal and child death audit", new ReportDeathAudit()),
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
