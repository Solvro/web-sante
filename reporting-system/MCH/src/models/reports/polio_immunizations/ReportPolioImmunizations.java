package models.reports.polio_immunizations;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.objects.report_elements.InvalidGraphTargetException;
import models.reports.BaseHeader;
import models.reports.BaseReport;
import models.reports.InvalidResultSetException;

import java.sql.SQLException;

public class ReportPolioImmunizations extends BaseReport {
    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
        super.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        this.title = "Polio Immunizations";
        this.header = new BaseHeader(this);
        this.targets = new PolioImmunizationsTargets();

        while (!reportFilled) {
            try {
                if (this.statistics == null) {
                    this.statistics = new PolioImmunizationsStatistics(this);
                }
                if (this.graph == null) {
                    this.graph = new PolioImmunizationsGraph(this);
                }
                if (this.needs == null) {
                    this.needs = new PolioImmunizationsNeeds(this);
                }
                if (this.actions == null) {
                    this.actions = new PolioImmunizationsActions(this);
                }
                if (this.related == null) {
                    this.related = new PolioImmunizationsRelated(this);
                }
                reportFilled = true;
            } catch (SQLException
                  | InvalidResultSetException
                  | InvalidGraphTargetException exception) {
                exceptionHandler(exception);
            }
        }
    }
}
