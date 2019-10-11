package reports;

import database.AdministrationLevelModels.*;
import database.LimeSurveyDatasource;
import database.Month;
import database.Year;
import reports.report_elements.*;

import java.util.ArrayList;

public abstract class Report implements ReportInterface{
    protected Header header;
    protected Vizualization vizualization;
    protected GeneralStatistics generalStatistics;
    protected TargetPopulation targetPopulation;
    protected Goals goals;
    protected NeedsAssesment needsAssesment;
    protected Graph graph;

    /*private String assessmentTitle;
    private ArrayList<Pair> AssessmentList;

    private String graph1Path;
    private String graph2Path;*/

    @Override
    public String getReportTitle() {
        return header.getTitle();
    }

    @Override
    public String getRegion() {
        return header.getRegion().toString();
    }

    @Override
    public String getProvince() {
        return header.getProvince().toString();
    }

    @Override
    public String getDistrict() {
        return header.getDistrict().toString();
    }

    @Override
    public String getLlg() {
        return header.getLlg().toString();
    }

    @Override
    public String getWard() {
        return header.getWard().toString();
    }

    @Override
    public String getCensusUnit() {
        return header.getCensusUnit().toString();
    }

    //ToDo: Add cluster
    @Override
    public String getCluster() {
        return "ToDo: Add cluster";
    }

    @Override
    public String getYear() {
        return header.getYear().toString();
    }

    @Override
    public String getMonth() {
        return header.getMonth().toString();
    }

    @Override
    public String getVisualizationLevel() {
        return vizualization.getVizualizationLevel();
    }

    @Override
    public String getVisualizationImage() {
        return vizualization.getVizualizationImage();
    }

    @Override
    public ArrayList<GeneralStatistics.GeneralStatistic> getGeneralStatistics() {
        return generalStatistics.getGeneralStatistics();
    }

    @Override
    public ArrayList<TargetPopulation.PopulationTarget> getTargetPopulation() {
        return targetPopulation.getTargetPopulation();
    }

    @Override
    public String getAssessmentTitle() {
        return needsAssesment.getTitle();
    }

    @Override
    public String getGeneralTarget() {
        return needsAssesment.getGeneralTarget();
    }

    @Override
    public ArrayList<NeedsAssesment.Need> getAssessmentList() {
        return needsAssesment.getNeeds();
    }

    @Override
    public ArrayList<String> getGoals() {
        return goals.getGoals();
    }

    @Override
    public String getGraphTitle() {
        return graph.getTitle();
    }

    @Override
    public ArrayList<Graph.Series> getGraphSeries() {
        return graph.getSeries();
    }

    /*@Override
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

    }*/

    //ToDo: Add cluster and vizualization level
    public void fillReport(String title, Region region, Province province, District district, LLG llg, Ward ward,
                           CensusUnit censusUnit, Year year, Month month) throws Exception{
        System.out.println("Report.fillreport");

        this.header = new Header(title, region, province, district, llg, ward, censusUnit, year, month);

        /*Vizualization vizualization;*/

        generalStatistics = LimeSurveyDatasource.getGeneralStatistics(province, district, llg, ward, censusUnit, year, month);
    }

    @Override
    public String toString() {
        return "\n" + header.toString() + "\n" + generalStatistics.toString() + "\n" + needsAssesment.toString();
    }
}
