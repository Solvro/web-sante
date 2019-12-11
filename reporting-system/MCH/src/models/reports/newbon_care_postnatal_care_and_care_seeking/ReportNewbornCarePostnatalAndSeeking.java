package models.reports.newbon_care_postnatal_care_and_care_seeking;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.interfaces.Report;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportNewbornCarePostnatalAndSeeking  extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Maternal and child death audit";
        this.header = new BaseHeader(this);
        this.statistics = new NewbornCarePCAndCS_Statistics(this);
        this.targets = new NewbornCarePCAndCS_Targets();
        this.needs = new NewbornCarePCAndCS_Needs(this);
        this.graph = new NewbornCarePCAndCS_Graph(this);
        this.actions = new NewbornCarePCAndCS_Actions(this);
        this.related = new NewbornCarePCAndCS_Related(this);

    }
}
