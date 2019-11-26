package models.reports;

import models.interfaces.Report;
import models.reports.tetanus_toxoid_for_non_pregnant.ReportTetanusToxoid;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;

public enum ReportType {
    TETANUS_TOXOID_FOR_NON_PREGNANT("Tetanus toxoid for non pregnant", new ReportTetanusToxoid()),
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
