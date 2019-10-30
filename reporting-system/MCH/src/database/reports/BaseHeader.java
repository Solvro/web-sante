package database.reports;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.administration_levels.*;
import models.report_structure.Header;

public class BaseHeader implements Header {
    BaseReport report;

    public BaseHeader(BaseReport report) {
        this.report = report;
    }

    @Override
    public String getTitle() {
        return report.title;
    }

    @Override
    public Region getRegion() {
        return report.region;
    }

    @Override
    public Province getProvince() {
        return report.province;
    }

    @Override
    public District getDistrict() {
        return report.district;
    }

    @Override
    public LLG getLLG() {
        return report.llg;
    }

    @Override
    public Ward getWard() {
        return report.ward;
    }

    @Override
    public CensusUnit getCensusUnit() {
        return report.censusUnit;
    }

    @Override
    public Year getYear() {
        return report.year;
    }

    @Override
    public Month getMonth() {
        return report.month;
    }
}
