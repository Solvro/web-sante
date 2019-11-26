package models.reports.tetanus_toxoid_for_non_pregnant;

import database.reporting_period.Year;
import database.reporting_period.Month;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportTetanusToxoid extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Tetanus toxoid for non pregnant";
        this.header = new BaseHeader(this);
        this.statistics = new TetanusToxoidStatistics(this);
        this.targets = new TetanusToxoidTargets();
        this.needs = new TetanusToxoidNeeds(this);
        this.graph = new TetanusToxoidGraph(this);
        this.actions = new TetanusToxoidActions(this);
        this.related = new TetanusToxoidRelated(this);
    }
}
