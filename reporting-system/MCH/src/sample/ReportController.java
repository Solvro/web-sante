package sample;

import database.reporting_period.Month;
import database.reporting_period.Year;
import models.interfaces.Report;
import models.objects.administration.*;
import models.objects.report_elements.*;
import models.reports.ReportType;
import views.reports.ReportBuilder;

public class ReportController {
    Report report;

    public void createReport(Region region, Province province, District district,
                             LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                             Month month, ReportType reportType) {
        Report report = reportType.getReport();
        try {
            report.fillReport(region, province, district, llg, ward, censusUnit, year, month);
        } catch (Exception e) {
            //ToDo: Issue #47 - Reports generating and database exceptions handling
            e.printStackTrace();
        }
        this.report = report;
    }

    //ToDo: function returning ReportView - markdown
    public String generateMarkdown() {
        ReportBuilder report = new ReportBuilder();
        return report.generate(this.report, "C:\\Users\\kokoc\\Desktop\\sample");
    }

    //ToDo: Remove before release
    public void displayReport() {
        try {
            System.out.println("\nCLASS: " + report.getClass().getName());
            System.out.println("\nHEADER: " +
                    "\ntitle: " + report.getHeader().getTitle() +
                    "\nregion: " + report.getHeader().getRegion().getName() +
                    "\nprovince: " + report.getHeader().getProvince().getName() +
                    "\ndistrict: " + report.getHeader().getDistrict().getName() +
                    "\nllg: " + report.getHeader().getLLG().getName() +
                    "\nward: " + report.getHeader().getWard().getName() +
                    "\ncensusUnit: " + report.getHeader().getCensusUnit().getName() +
                    "\nyear: " + report.getHeader().getYear().toString() +
                    "\nmonth: " + report.getHeader().getMonth().toString());
            System.out.println("\nTARGETS:\n");
            for (String target: report.getTargets().getTargets()) {
                System.out.println(target);
            }
            System.out.println("\nNEEDS:" +
                    "\ntitle: " + report.getNeeds().getTitle() +
                    "\ngeneral target: " + report.getNeeds().getGeneralTarget());
            for (Need need: report.getNeeds().getNeeds()) {
                System.out.println(need.toString());
            }
            System.out.println("\nGRAPH:" +
                    "\ntitle:  " + report.getGraph().getTitle());
            System.out.println("categories:");
            for (String category: report.getGraph().getCategories()) {
                System.out.println(category);
            }
            System.out.println("Series:");
            for (GraphSeries series: report.getGraph().getSeries()) {
                System.out.println(series.toString());
            }
            System.out.println("Targets:");
            for (GraphTarget target: report.getGraph().getTargets()) {
                System.out.println(target.toString());
            }
            System.out.println("\nACTIONS:" +
                    "\ntitle: " + report.getActions().getTitle() +
                    "\ntarget: " + report.getActions().getTarget() +
                    "\ncomment: " + report.getActions().getComment() +
                    "\nactions: ");
            for (Action action: report.getActions().getActions()) {
                System.out.println(action.toString());
            }
            System.out.println("\nRELATED:" +
                    "\nrelated reports: " + report.getRelated().getRelatedReports().toString() +
                    "\nrelated lists:");
            for (SummaryList list: report.getRelated().getRelatedLists()) {
                System.out.println(list);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //TODO remove before release
    @Override
    public String toString() {
        StringBuilder out = new StringBuilder();
        try {
            out.append("\nCLASS:" + report.getClass().getName());
            out.append("\nHEADER:" +
                    "\ntitle: " + report.getHeader().getTitle() +
                    "\nregion: " + report.getHeader().getRegion().getName() +
                    "\nprovince: " + report.getHeader().getProvince().getName() +
                    "\ndistrict: " + report.getHeader().getDistrict().getName() +
                    "\nllg: " + report.getHeader().getLLG().getName() +
                    "\nward: " + report.getHeader().getWard().getName() +
                    "\ncensusUnit: " + report.getHeader().getCensusUnit().getName() +
                    "\nyear: " + report.getHeader().getYear().toString() +
                    "\nmonth: " + report.getHeader().getMonth().toString());
            out.append("\nSTATISTICS:" +
                    "\npopulation: " + report.getStatistics().getGeneralStatistics().getPopulation() +
                    "\narea: " + report.getStatistics().getGeneralStatistics().getArea() +
                    "\nhouseholds: " + report.getStatistics().getGeneralStatistics().getHouseholds());

            for (Target target: report.getStatistics().getTargetPopulation()) {
                out.append("\n" + target.getName() + ": " + target.getValue());
            }

            out.append("\nTARGETS:");
            for (String target: report.getTargets().getTargets()) {
                out.append("\n" + target);
            }
            out.append("\nNEEDS:" +
                    "\ntitle: " + report.getNeeds().getTitle() +
                    "\ngeneral target: " + report.getNeeds().getGeneralTarget());
            for (Need need: report.getNeeds().getNeeds()) {
                out.append("\n" + need.getName() + need.getValue() + ": target: " + need.getTarget());
            }
            out.append("\nGRAPH:" +
                    "\ntitle:  " + report.getGraph().getTitle());
            out.append("\ncategories:");
            for (String category: report.getGraph().getCategories()) {
                out.append("\n" + category);
            }
            out.append("\nSeries:");
            for (GraphSeries series: report.getGraph().getSeries()) {
                out.append("\n" + series.toString());
            }
            out.append("\nTargets:");
            for (GraphTarget target: report.getGraph().getTargets()) {
                out.append("\n" + target.toString());
            }
            out.append("\nACTIONS:" +
                    "\ntitle: " + report.getActions().getTitle() +
                    "\ntarget: " + report.getActions().getTarget() +
                    "\ncomment: " + report.getActions().getComment() +
                    "\nactions: ");
            for (Action action: report.getActions().getActions()) {
                out.append("\n" + action.toString());
            }
            out.append("\nRELATED:" +
                    "\nrelated reports: " + report.getRelated().getRelatedReports().toString() +
                    "\nrelated lists:");
            for (SummaryList list: report.getRelated().getRelatedLists()) {
                out.append("\n" + list);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return out.toString();
    }
}
