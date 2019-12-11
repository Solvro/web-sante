package models.reports.vitamin_a_and_deworming;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportVitaminADeworming extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Vitamin A and Deworming";
        this.header = new BaseHeader(this);
        this.targets = new VitaminADewormingTargets();

        while (!reportFilled) {
            try {
                if (this.statistics == null) {
                    this.statistics = new VitaminADewormingStatistics(this);
                }
                if (this.graph == null) {
                    this.graph = new VitaminADewormingGraph(this);
                }
                if (this.needs == null) {
                    this.needs = new VitaminADewormingNeeds(this);
                }
                if (this.actions == null) {
                    this.actions = new VitaminADewormingActions(this);
                }
                if (this.related == null) {
                    this.related = new VitaminADewormingRelated(this);
                }
                reportFilled = true;
            } catch (Exception exception) {
                exceptionHandler(exception);
            }
        }
    }
}
