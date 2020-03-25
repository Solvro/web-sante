package models.reports;

import models.interfaces.Report;
import models.reports.polio_immunizations.ReportPolioImmunizations;
import models.reports.primary_and_secondary_education.ReportEducation;
import models.reports.newborn_care_breastfeeding_and_kmc.ReportNewbornCareBreastfeedingAndKmc;
import models.reports.newbon_care_postnatal_care_and_care_seeking.ReportNewbornCarePostnatalAndSeeking;
import models.reports.tetanus_toxoid_for_non_pregnant.ReportTetanusToxoid;
import models.reports.maternal_and_child_death_audit.ReportDeathAudit;
import models.reports.vitamin_a_and_deworming.ReportVitaminADeworming;
import models.reports.skin_diseases.ReportSkinDiseases;

public enum ReportType {
    VITAMIN_A_AND_DEWORMING ("Vitamin A and deworming") {
        @Override
        public Report getReport() {
            return new ReportVitaminADeworming();
        }
    },
    PRIMARY_AND_SECONDARY_EDUCATION ("Primary and secondary education") {
        @Override
        public Report getReport() {
            return new ReportEducation();
        }
    },
    NEWBORN_CARE_BREASTFEEDING_AND_KMC("Newborn Care: Breastfeeding and KMC") {
        @Override
        public Report getReport() {
            return new ReportNewbornCareBreastfeedingAndKmc();
        }
    },
    NEWBORN_CARE_POSTNATAL_CARE_AND_CARE_SEEKING("Newborn care: postnatal care & care-seeking") {
        @Override
        public Report getReport() {
            return new ReportNewbornCarePostnatalAndSeeking();
        }
    },
    SKIN_DISEASES_IN_CHILDREN("Skin diseases in children") {
        @Override
        public Report getReport() {
            return new ReportSkinDiseases();
        }
    },
    TETANUS_TOXOID_FOR_NON_PREGNANT("Tetanus toxoid for non pregnant") {
        @Override
        public Report getReport() {
            return new ReportTetanusToxoid();
        }
    },
    MATERNAL_AND_CHILD_DEATH_AUDIT ("Maternal and child death audit") {
        @Override
        public Report getReport() {
            return new ReportDeathAudit();
        }
    },
    POLIO_IMMUNIZATIONS ("Polio immunizations") {
        @Override
        public Report getReport() {
            return new ReportPolioImmunizations();
        }
    };

    String title;

    ReportType(String title) {
        this.title = title;
    }

    public Report getReport() {
        return null;
    }

    @Override
    public String toString() {
        return title;
    }
}
