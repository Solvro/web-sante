package database.reports.vitamin_a_and_deworming;

import database.reporting_period.Month;
import database.reporting_period.Year;
import database.reports.BaseHeader;
import database.reports.BaseReport;
import models.administration_levels.*;
import models.report_structure.*;

public class ReportVitaminADeworming extends BaseReport {
    public ReportVitaminADeworming(Region region, Province province, District district, LLG llg,
                                   Ward ward, CensusUnit censusUnit, Year year, Month month) {
        super(region, province, district, llg, ward, censusUnit, year, month);

        this.title = "Vitamin A and Deworming";
        this.header = new BaseHeader(this);
        this.statistics = new VitaminADewormingStatistics(this);
        this.targets = new VitaminADewormingTargets(this);
        this.graph = new VitaminADewormingGraph(this);
        this.needs = new VitaminADewormingNeeds(this);
        this.actions = new VitaminADewormingActions(this);
        this.related = new VitaminADewormingRelated(this);
    }
}
