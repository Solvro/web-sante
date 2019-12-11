package models.reports.maternal_and_child_death_audit;

import database.reporting_period.Year;
import database.reporting_period.Month;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportDeathAudit extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Maternal and child death audit";
        this.header = new BaseHeader(this);
        this.targets = new DeathAuditTargets();
        while (!reportFilled) {
            try {
                if (this.statistics == null) {
                    this.statistics = new DeathAuditStatistics(this);
                }
                if (this.graph == null) {
                    this.graph = new DeathAuditGraph(this);
                }
                if (this.needs == null) {
                    this.needs = new DeathAuditNeeds(this);
                }
                if (this.actions == null) {
                    this.actions = new DeathAuditActions(this);
                }
                if (this.related == null) {
                    this.related = new DeathAuditRelated(this);
                }
                reportFilled = true;
            } catch (Exception exception) {
                exceptionHandler(exception);
            }
        }
    }
}
