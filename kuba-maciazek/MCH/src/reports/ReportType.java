package reports;

import reports.reports_classes.R1_VitaminA_Deworming;
import reports.reports_classes.R2_ChildrenSkinDiseases;
import reports.reports_classes.R3_SchoolEntryExitImm;

public enum ReportType {
    SCHOOL_ENTRY_EXIT_IMMUNIZATION ("School \"entry\" and \"exit\" immunizations", new R3_SchoolEntryExitImm()),
    CHILDREN_SKIN_DISEASES ("Skin diseases in children", new R2_ChildrenSkinDiseases()),
    VITAMIN_A_AND_DEWORMING ("Vitamin A and deworming", new R1_VitaminA_Deworming());

    String title;
    ReportInterface report;

    ReportType(String title, ReportInterface report) {
        this.title = title;
        this.report = report;
    }

    public ReportInterface getReport() {
        return report;
    }

    @Override
    public String toString() {
        return title;
    }
}

    /*CHILDREN_IMMUNIZATIONS,
    IMMUNOZATIONS_GIVEN_AT_BIRTH,
    MATERNAL_AD_CHILD_DEATH_AUDIT,
    MEASLES_AND_RUBELLA_IMMUNIZATIONS,
    NC_BREST_FEEDING_AND_KMC,
    NC_POSTNATAL_CARE_AND_CARE_SEEKING,
    PENTAVALENT_IMMUNIZATION,
    PNEUMOCOCCAL_IMMUNIZATION,
    POLIO_IMMUNIZATIONS,
    PRIMARY_AND_SECONDARY_EDUCATION,
    SKIN_DISEASES_IN_CHILDREN,
    TETANUS_TOXID_FOR_NON_PREGNANT,
    VITAMIN_A_AND_DEWORMING;*/