package reports;

import database.AdministrationLevelModels.*;
import database.Month;
import database.Year;
import reports.report_elements.GeneralStatistics;
import reports.report_elements.Graph;
import reports.report_elements.NeedsAssesment;
import reports.report_elements.TargetPopulation;

import java.util.ArrayList;
import java.util.List;

public interface ReportInterface {
    void fillReport(String title, Region region, Province province, District district, LLG llg, Ward ward,
                    CensusUnit censusUnit, Year year, Month month) throws Exception;

    String getReportTitle();

    String getRegion();
    String getProvince();
    String getDistrict();
    String getLlg();
    String getWard();
    String getCensusUnit();
    String getCluster();

    String getVisualizationLevel();
    String getVisualizationImage();

    String getYear();
    String getMonth();

    ArrayList<GeneralStatistics.GeneralStatistic> getGeneralStatistics();
    ArrayList<TargetPopulation.PopulationTarget> getTargetPopulation();

    String getAssessmentTitle();
    String getGeneralTarget();
    ArrayList<NeedsAssesment.Need> getAssessmentList();

    ArrayList<String> getGoals();

    String getGraphTitle();
    ArrayList<Graph.Series> getGraphSeries();

    String toString();

    /*String getGraph1Path();
    String getGraph2Path();

    void setReportTitle(String reportTitle);
    void setReportLevel(String region, String province, String district,
                        String llg, String ward, String censusUnit, String cluster);

    void setVisualizationLevel(String visualizationLevel, String visualizationPath);

    void setReportPeriod(String year, String month);

    void setGeneralStatistics(String population, String totalArea, String householdsNO);

    void setTargetPopulation(ArrayList<Pair> targetPopulation);

    void setGoals(ArrayList<String> goals);

    void setAssesment(String assessmentTitle, ArrayList<Pair> assessmentList);*/


    /*void setSummary(String summaryTitle, String summaryTip, List<>);
    TO BE SET INDEPENDENTLY
*/
}
