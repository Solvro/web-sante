package models.reports;

import models.interfaces.Report;
import models.reports.newborn_care_breastfeeding_and_kmc.ReportNewbornCareBreastfeedingAndKmc;
import models.reports.newbon_care_postnatal_care_and_care_seeking.ReportNewbornCarePostnatalAndSeeking;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;
<<<<<<< HEAD
import models.reports.primary_and_secondary_education.ReportEducation;

public enum ReportType {
    NEWBORN_CARE_BREASTFEEDING_AND_KMC ("Newborn care: breastfeeding and KMC", new ReportNewbornCareBreastfeedingAndKmc()),
    PRIMARY_AND_SECONDARY_EDUCATION ("Primary and secondary education", new ReportEducation()),
    NEWBORN_CARE_POSTNATAL_CARE_AND_CARE_SEEKING("Newborn care: postnatal care & care-seeking", new ReportNewbornCarePostnatalAndSeeking()),
=======
import models.reports.skin_diseases.ReportSkinDiseases;

public enum ReportType {
    SKIN_DISEASES_IN_CHILDREN("Skin diseases in children", new ReportSkinDiseases()),
>>>>>>> 34-skin-diseases-in-children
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
