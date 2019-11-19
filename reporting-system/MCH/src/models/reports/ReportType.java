package models.reports;

import models.interfaces.Report;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;
import models.reports.skin_diseases.ReportSkinDiseases;

public enum ReportType {
    SKIN_DISEASES_IN_CHILDREN("Skin diseases in children", new ReportSkinDiseases()),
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
