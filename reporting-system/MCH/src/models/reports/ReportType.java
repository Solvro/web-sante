package models.reports;

import models.interfaces.Report;
import models.reports.primary_and_secondary_education.ReportEducation;
import models.reports.newborn_care_breastfeeding_and_kmc.ReportNewbornCareBreastfeedingAndKmc;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;

public enum ReportType {
    NEWBORN_CARE_BREASTFEEDING_AND_KMC ("Newborn care: breastfeeding and KMC", new ReportNewbornCareBreastfeedingAndKmc()),
    PRIMARY_AND_SECONDARY_EDUCATION ("Primary and secondary education", new ReportEducation()),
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
