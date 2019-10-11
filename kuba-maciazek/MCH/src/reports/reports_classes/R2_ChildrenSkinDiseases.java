package reports.reports_classes;

import models.Pair;
import reports.Report2;

import java.util.ArrayList;

public class R2_ChildrenSkinDiseases extends Report2 {
    public R2_ChildrenSkinDiseases(String reportTitle, String region, String province, String district, String llg, String ward, String censusUnit, String cluster, String visualizationLevel, String visualizationPath, String year, String month, ArrayList<String> generalStatistics, ArrayList<Pair> targetPopulation, ArrayList<String> goals, String assessmentTitle, ArrayList<Pair> assessmentList, String graph1Path, String graph2Path) {
        super(reportTitle, region, province, district, llg, ward, censusUnit, cluster, visualizationLevel, visualizationPath, year, month, generalStatistics, targetPopulation, goals, assessmentTitle, assessmentList, graph1Path, graph2Path);
    }

    public R2_ChildrenSkinDiseases() {
    }
}
