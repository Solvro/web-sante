package models.interfaces;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;

import java.sql.SQLException;

public interface Report {
    void fillReport(Region region, Province province, District district,
                    LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                    Month month) throws SQLException;
    Header getHeader();
    Statistics getStatistics();
    Targets getTargets();
    Graph getGraph();
    Needs getNeeds();
    Actions getActions();
    Related getRelated();
}
