package models.report_structure;

public interface Report {
    Header getHeader();
    Statistics getStatistics();
    Targets getTargets();
    Graph getGraph();
    Needs getNeeds();
    Actions getActions();
    Related getRelated();
}
