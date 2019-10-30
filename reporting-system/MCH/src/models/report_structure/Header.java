package models.report_structure;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.administration_levels.*;

public interface Header {
    String getTitle();
    Region getRegion();
    Province getProvince();
    District getDistrict();
    LLG getLLG();
    Ward getWard();
    CensusUnit getCensusUnit();

    //ToDo: Define what's with cluster
    /*Cluster getCluster();*/

    Year getYear();
    Month getMonth();
}
