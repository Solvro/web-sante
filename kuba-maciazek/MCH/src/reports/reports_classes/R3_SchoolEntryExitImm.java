package reports.reports_classes;

import models.Pair;
import reports.Report3;

import java.util.ArrayList;

public class R3_SchoolEntryExitImm extends Report3 {
    public R3_SchoolEntryExitImm(String reportTitle, String region, String province, String district, String llg, String ward, String censusUnit, String cluster, String visualizationLevel, String visualizationPath, String year, String month, ArrayList<String> generalStatistics, ArrayList<Pair> targetPopulation, ArrayList<String> goals, String assessmentTitle, ArrayList<Pair> assessmentList, String graph1Path, String graph2Path) {
        super(reportTitle, region, province, district, llg, ward, censusUnit, cluster, visualizationLevel, visualizationPath, year, month, generalStatistics, targetPopulation, goals, assessmentTitle, assessmentList, graph1Path, graph2Path);
    }

    public R3_SchoolEntryExitImm() {
    }
}
