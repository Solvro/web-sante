package models.reports;

import models.interfaces.Report;
import models.reports.maternal_and_child_death_audit.ReportDeathAudit;

public enum ReportType {
    MATERNAL_AND_CHILD_DEATH_AUDIT ("Maternal and child death audit", new ReportDeathAudit());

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
