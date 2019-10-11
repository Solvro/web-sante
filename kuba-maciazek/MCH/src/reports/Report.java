package reports;

import models.Pair;

import java.util.ArrayList;

public abstract class Report implements ReportInterface{
    private String reportTitle;

    private String region;
    private String province;
    private String district;
    private String llg;
    private String ward;
    private String censusUnit;
    private String cluster;

    private String visualizationLevel;
    private String visualizationPath;

    private String year;
    private String month;

    private ArrayList<String> generalStatistics;
    private ArrayList<Pair> targetPopulation;

    private ArrayList<String> goals;

    private String assessmentTitle;
    private ArrayList<Pair> AssessmentList;

    private String graph1Path;
    private String graph2Path;

    //TODO: associated reports
    //TODO: printable lists

    public Report(String reportTitle, String region, String province, String district, String llg, String ward,
                  String censusUnit, String cluster, String visualizationLevel, String visualizationPath, String year,
                  String month, ArrayList<String> generalStatistics, ArrayList<Pair> targetPopulation, ArrayList<String> goals,
                  String assessmentTitle, ArrayList<Pair> assessmentList, String graph1Path, String graph2Path) {
        this.reportTitle = reportTitle;
        this.region = region;
        this.province = province;
        this.district = district;
        this.llg = llg;
        this.ward = ward;
        this.censusUnit = censusUnit;
        this.cluster = cluster;
        this.visualizationLevel = visualizationLevel;
        this.visualizationPath = visualizationPath;
        this.year = year;
        this.month = month;
        this.generalStatistics = generalStatistics;
        this.targetPopulation = targetPopulation;
        this.goals = goals;
        this.assessmentTitle = assessmentTitle;
        AssessmentList = assessmentList;
        this.graph1Path = graph1Path;
        this.graph2Path = graph2Path;
    }

    public Report() {
        this("missing", "missing", "missing", "missing", "missing", "missing",
                "missing", "missing", "missing", "missing", "missing",
                "missing", null, null, null,
                "missing", null, "missing", "missing");
    }


    @Override
    public String getReportTitle() {
        return reportTitle;
    }

    @Override
    public String getRegion() {
        return region;
    }

    @Override
    public String getProvince() {
        return province;
    }

    @Override
    public String getDistrict() {
        return district;
    }

    @Override
    public String getLlg() {
        return llg;
    }

    @Override
    public String getWard() {
        return ward;
    }

    @Override
    public String getCensusUnit() {
        return censusUnit;
    }

    @Override
    public String getCluster() {
        return cluster;
    }

    @Override
    public String getVisualizationLevel() {
        return visualizationLevel;
    }

    @Override
    public String getVisualizationPath() {
        return visualizationPath;
    }

    @Override
    public String getYear() {
        return year;
    }

    @Override
    public String getMonth() {
        return month;
    }

    @Override
    public ArrayList<String> getGeneralStatistics() {
        return generalStatistics;
    }

    @Override
    public ArrayList<Pair> getTargetPopulation() {
        return targetPopulation;
    }

    @Override
    public ArrayList<String> getGoals() {
        return goals;
    }

    @Override
    public String getAssessmentTitle() {
        return assessmentTitle;
    }

    @Override
    public ArrayList<Pair> getAssessmentList() {
        return AssessmentList;
    }

    @Override
    public String getGraph1Path() {
        return graph1Path;
    }

    @Override
    public String getGraph2Path() {
        return graph2Path;
    }

    @Override
    public void setReportTitle(String reportTitle) {
        this.reportTitle = reportTitle;
    }

    @Override
    public void setReportLevel(String region, String province, String district, String llg, String ward,
                               String censusUnit, String cluster) {
        this.region= region;
        this.province = province;
        this.district = district;
        this.llg = llg;
        this.ward = ward;
        this.censusUnit = censusUnit;
        this.cluster = cluster;
    }

    @Override
    public void setVisualizationLevel(String visualizationLevel, String visualizationPath) {
        this.visualizationLevel = visualizationLevel;
        this.visualizationPath = visualizationPath;
    }

    @Override
    public void setReportPeriod(String year, String month) {
        this.year = year;
        this.month = month;
    }

    @Override
    public void setGeneralStatistics(String population, String totalArea, String householdsNO) {
        this.generalStatistics = new ArrayList<String>();
        this.generalStatistics.add(population);
        this.generalStatistics.add(totalArea);
        this.generalStatistics.add(householdsNO);
    }

    @Override
    public void setTargetPopulation(ArrayList<Pair> targetPopulation) {

    }

    @Override
    public void setGoals(ArrayList<String> goals) {

    }

    @Override
    public void setAssesment(String assessmentTitle, ArrayList<Pair> assessmentList) {

    }
}
