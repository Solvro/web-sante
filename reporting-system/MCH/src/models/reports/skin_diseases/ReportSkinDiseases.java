package models.reports.skin_diseases;

import database.reporting_period.Year;
import database.reporting_period.Month;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;

public class ReportSkinDiseases extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Skin diseases in children";
        this.header = new BaseHeader(this);
        this.statistics = new SkinDiseasesStatistics(this);
        this.targets = new SkinDiseasesTargets();
        this.needs = new SkinDiseasesNeeds(this);
        this.graph = new SkinDiseasesGraph(this);
        this.actions = new SkinDiseasesActions(this);
        this.related = new SkinDiseasesRelated(this);
    }
    //Suggestions:
    //List three in related links to names of children. I didn't created it due to no data.
}

