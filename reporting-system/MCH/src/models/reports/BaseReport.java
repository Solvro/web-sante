package models.reports;

import database.Datasource;
import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.interfaces.*;

import java.sql.SQLException;
import java.sql.SQLTimeoutException;

public abstract class BaseReport implements Report {
    protected String title;
    protected int errorsLimit;
    protected boolean reportFilled;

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

    public BaseReport() {
        this.statistics = null;
        this.graph = null;
        this.needs = null;
        this.actions = null;
        this.related = null;
        this.reportFilled = false;
        this.errorsLimit  = Datasource.QUERY_ERR_LIMIT;
    }

    @Override
    public void fillReport(Region region, Province province, District district,
                           LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                           Month month) throws Exception {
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

    protected void exceptionHandler(Exception exception) throws Exception{
        if (exception instanceof SQLTimeoutException) {
            errorsLimit--;
            if(errorsLimit == 0) {
                throw exception;
            }
        } else if (exception instanceof SQLException) {
            throw exception;
        } else {
            throw exception;
        }
        Thread.sleep(Datasource.QUERY_EXEC_TIMEOUT);
    }
}
