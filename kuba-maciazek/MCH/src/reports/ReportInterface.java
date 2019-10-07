package reports;

import models.Pair;

import java.util.ArrayList;
import java.util.List;

public interface ReportInterface {
    String getReportTitle();

    String getRegion();
    String getProvince();
    String getDistrict();
    String getLlg();
    String getWard();
    String getCensusUnit();
    String getCluster();

    String getVisualizationLevel();
    String getVisualizationPath();

    String getYear();
    String getMonth();

    ArrayList<String> getGeneralStatistics();
    ArrayList<Pair> getTargetPopulation();

    ArrayList<String> getGoals();

    String getAssessmentTitle();
    ArrayList<Pair> getAssessmentList();

    String getGraph1Path();
    String getGraph2Path();

    void setReportTitle(String reportTitle);
    void setReportLevel(String region, String province, String district,
                        String llg, String ward, String censusUnit, String cluster);

    void setVisualizationLevel(String visualizationLevel, String visualizationPath);

    void setReportPeriod(String year, String month);

    void setGeneralStatistics(String population, String totalArea, String householdsNO);

    void setTargetPopulation(ArrayList<Pair> targetPopulation);

    void setGoals(ArrayList<String> goals);

    void setAssesment(String assessmentTitle, ArrayList<Pair> assessmentList);


    /*void setSummary(String summaryTitle, String summaryTip, List<>);
    TO BE SET INDEPENDENTLY
*/
}
