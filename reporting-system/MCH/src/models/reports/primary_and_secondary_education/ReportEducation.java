package models.reports.primary_and_secondary_education;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportEducation extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Primary and secondary education";
        this.header = new BaseHeader(this);
        this.statistics = new EducationStatistics(this);
        /*
        this.targets = new VitaminADewormingTargets();
        this.graph = new VitaminADewormingGraph(this);
        this.needs = new VitaminADewormingNeeds(this);
        this.actions = new VitaminADewormingActions(this);
        this.related = new VitaminADewormingRelated(this);
        */
    }
}
