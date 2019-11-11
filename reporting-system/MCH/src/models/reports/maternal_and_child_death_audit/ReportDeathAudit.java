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
        this.statistics = new DeathAuditStatistics(this);
        this.targets = new DeathAuditTargets();
        this.graph = new DeathAuditGraph(this);
        this.needs = new DeathAuditNeeds(this);
        this.actions = new DeathAuditActions(this);
        this.related = new DeathAuditRelated(this);
    }
}
