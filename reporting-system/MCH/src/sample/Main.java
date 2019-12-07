package sample;

import database.Datasource;
import database.reporting_period.Month;
import database.reporting_period.Year;
import models.objects.administration.*;
import models.reports.ReportType;
import views.reports.FileSupport;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Datasource.openConnection();

        //Developement report display ToDo: Remove before release
//        Default:
//        ReportController reportController = new ReportController();
//        reportController.createReport(new Region("Momase", new ArrayList<>()),
//                new Province("Madang", "13"),
//                new District("Sumkar", "13", "05"),
//                new LLG("Sumgilbar Rular", "13", "05", "14"),
//                new Ward("Megiar", "13", "05", "14", "12"),
//                new CensusUnit("Megiar", "13", "05", "14", "12", "008"),
//                Year._2018, Month.MARCH, ReportType.VITAMIN_A_AND_DEWORMING);
        ReportController reportController = new ReportController();
        reportController.createReport(new Region("Momase", new ArrayList<>()),
                new Province("Madang", "13"),
                new District("Sumkar", "13", "05"),
                new LLG("Sumgilbar Rular", "13", "05", "14"),
                new Ward("Megiar", "13", "05", "14", "12"),
                new CensusUnit("Megiar", "13", "05", "14", "12", "008"),
                Year._2019, Month.JANUARY, ReportType.VITAMIN_A_AND_DEWORMING);
        //reportController.displayReport();

        //MdReport report = new MdReport();
        //System.out.println(reportController.toString());

        //String out = report.generate(reportController.toString());

        reportController.generateMarkdown();

        Datasource.closeConnection();
    }
}
