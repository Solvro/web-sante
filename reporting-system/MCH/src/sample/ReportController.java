package sample;

import database.Datasource;
import database.reporting_period.Month;
import database.reporting_period.Year;
import models.interfaces.Report;
import models.objects.administration.*;
import models.objects.report_elements.*;
import models.reports.ReportType;

import java.sql.SQLException;
import java.util.Locale;

public class ReportController {
    Report report;

    public void createReport(Region region, Province province, District district,
                             LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                             Month month, ReportType reportType) throws Exception{
        System.out.println("------------------------REPORT-----------------------");
        Report report = reportType.getReport();
        int connErrors = Datasource.MAX_RECONNECTS;
        this.report = null;

        while (this.report == null) {
            System.out.println("iter");
            try {
                Datasource.openConnection();
                report.fillReport(region, province, district, llg, ward, censusUnit, year, month);
                this.report = report;
                System.out.println("this.report");
            } catch (SQLException e) {
                e.printStackTrace();
                connErrors--;
                if (connErrors == 0) {
                    throw e;
                }
                try {
                    Thread.sleep(Datasource.INITIAL_TIMEOUT*1000);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            } catch (Exception e) {
                e.printStackTrace();
                throw e;
            } finally {
                try {
                    Datasource.closeConnection();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    //ToDo: function returning ReportView - markdown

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
            System.out.println("\nTARGETS:");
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
}
