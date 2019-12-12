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
        this.title = "Newborn care: postnatal care & care-seeking";
        this.header = new BaseHeader(this);
        this.targets = new NewbornCarePCAndCS_Targets();

        while (!reportFilled) {
            try {
                if (this.statistics == null) {
                    this.statistics = new NewbornCarePCAndCS_Statistics(this);
                }
                if (this.graph == null) {
                    this.graph = new NewbornCarePCAndCS_Graph(this);
                }
                if (this.needs == null) {
                    this.needs = new NewbornCarePCAndCS_Needs(this);
                }
                if (this.actions == null) {
                    this.actions = new NewbornCarePCAndCS_Actions(this);
                }
                if (this.related == null) {
                    this.related = new NewbornCarePCAndCS_Related(this);
                }
                reportFilled = true;
            } catch (Exception exception) {
                exceptionHandler(exception);
            }
        }
    }
}
