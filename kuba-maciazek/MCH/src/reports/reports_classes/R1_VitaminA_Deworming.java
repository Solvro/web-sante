package reports.reports_classes;

import database.AdministrationLevelModels.*;
import database.Month;
import database.Year;
import database.report_queries.R1_VitaminA_Deworming_Queries;
import reports.Report1;

public class R1_VitaminA_Deworming extends Report1 {
    @Override
    public void fillReport(String title, Region region, Province province, District district, LLG llg, Ward ward,
                           CensusUnit censusUnit, Year year, Month month) throws Exception{
        super.fillReport(title, region, province, district, llg, ward, censusUnit, year, month);
        needsAssesment = R1_VitaminA_Deworming_Queries.getNeedsAssesment(province, district, llg, ward, censusUnit, year, month);
        graph = R1_VitaminA_Deworming_Queries.getGraphData(province, district, llg, ward, censusUnit, year);

        /*TargetPopulation targetPopulation;
        Goals goals;*/
    }
}
