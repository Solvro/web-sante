package models.reports.newborn_care_breastfeeding_and_kmc;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportNewbornCareBreastfeedingAndKmc extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Newborn care: breastfeeding and KMC";
        this.header = new BaseHeader(this);
        this.statistics = new NewbornCareBreastfeedingAndKmcStatistics(this);
        this.targets = new NewbornCareBreastfeedingAndKmcTargets();
        this.graph = new NewbornCareBreastfeedingAndKmcGraph(this);
        this.needs = new NewbornCareBreastfeedingAndKmcNeeds(this);
        this.actions = new NewbornCareBreastfeedingAndKmcActions(this);
        this.related = new NewbornCareBreastfeedingAndKmcRelated(this);
    }
}

