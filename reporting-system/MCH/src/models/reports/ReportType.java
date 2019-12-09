package models.reports;

import models.interfaces.Report;
<<<<<<< HEAD
import models.reports.newborn_care_breastfeeding_and_kmc.ReportNewbornCareBreastfeedingAndKmc;
import models.reports.newbon_care_postnatal_care_and_care_seeking.ReportNewbornCarePostnatalAndSeeking;
import models.reports.tetanus_toxoid_for_non_pregnant.ReportTetanusToxoid;
=======
import models.reports.maternal_and_child_death_audit.ReportDeathAudit;
>>>>>>> 36-children-immunizations
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;
import models.reports.primary_and_secondary_education.ReportEducation;
import models.reports.skin_diseases.ReportSkinDiseases;

public enum ReportType {
<<<<<<< HEAD
    NEWBORN_CARE_BREASTFEEDING_AND_KMC ("Newborn care: breastfeeding and KMC", new ReportNewbornCareBreastfeedingAndKmc()),
    PRIMARY_AND_SECONDARY_EDUCATION ("Primary and secondary education", new ReportEducation()),
    NEWBORN_CARE_POSTNATAL_CARE_AND_CARE_SEEKING("Newborn care: postnatal care & care-seeking", new ReportNewbornCarePostnatalAndSeeking()),
    SKIN_DISEASES_IN_CHILDREN("Skin diseases in children", new ReportSkinDiseases()),
    TETANUS_TOXOID_FOR_NON_PREGNANT("Tetanus toxoid for non pregnant", new ReportTetanusToxoid()),
=======
    MATERNAL_AND_CHILD_DEATH_AUDIT ("Maternal and child death audit", new ReportDeathAudit()),
>>>>>>> 36-children-immunizations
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
