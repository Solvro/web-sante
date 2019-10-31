package models.reports.vitamin_a_and_deworming;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.reports.BaseHeader;
import models.reports.BaseReport;
import models.reports.vitamin_a_and_deworming.*;

import java.sql.SQLException;

public class ReportVitaminADeworming extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws SQLException {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Vitamin A and Deworming";
        this.header = new BaseHeader(this);
        this.statistics = new VitaminADewormingStatistics(this);
        this.targets = new VitaminADewormingTargets();
        this.graph = new VitaminADewormingGraph(this);
        this.needs = new VitaminADewormingNeeds(this);
        this.actions = new VitaminADewormingActions(this);
        this.related = new VitaminADewormingRelated(this);
    }
}
