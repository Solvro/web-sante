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
        this.targets = new EducationTargets();
        while (!reportFilled) {
            try {
                if (this.statistics == null) {
                    this.statistics = new EducationStatistics(this);
                }
                if (this.graph == null) {
                    this.graph = new EducationGraph(this);
                }
                if (this.needs == null) {
                    this.needs = new EducationNeeds(this);
                }
                if (this.actions == null) {
                    this.actions = new EducationActions(this);
                }
                if (this.related == null) {
                    this.related = new EducationRelated(this);
                }
                reportFilled = true;
            } catch (Exception exception) {
                exceptionHandler(exception);
            }
        }
    }
}
