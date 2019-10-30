package database.reports;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.administration_levels.*;
import models.report_structure.*;

public abstract class BaseReport implements Report {
    protected String title;

    Region region;
    Province province;
    District district;
    LLG llg;
    Ward ward;
    CensusUnit censusUnit;

    //ToDo: Decide what with cluster
    /*Cluster cluster;*/

    Year year;
    Month month;

    protected BaseHeader header;
    protected Statistics statistics;
    protected Targets targets;
    protected Graph graph;
    protected Needs needs;
    protected Actions actions;
    protected Related related;

    public BaseReport(Region region, Province province, District district,
                      LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                      Month month) {
        this.region = region;
        this.province = province;
        this.district = district;
        this.llg = llg;
        this.ward = ward;
        this.censusUnit = censusUnit;
        this.year = year;
        this.month = month;
    }

    @Override
    public Header getHeader() {
        return header;
    }

    @Override
    public Statistics getStatistics() {
        return statistics;
    }

    @Override
    public Targets getTargets() {
        return targets;
    }

    @Override
    public Graph getGraph() {
        return graph;
    }

    @Override
    public Needs getNeeds() {
        return needs;
    }

    @Override
    public Actions getActions() {
        return actions;
    }

    @Override
    public Related getRelated() {
        return related;
    }
}
