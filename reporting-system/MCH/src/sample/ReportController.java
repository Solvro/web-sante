package sample;

import database.Datasource;
import database.reporting_period.Month;
import database.reporting_period.Year;
import models.interfaces.Report;
import models.objects.administration.*;
import models.objects.report_elements.*;
import models.reports.ReportType;
import views.reports.ReportBuilder;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Locale;

public class ReportController {
    Report report;

    public void createReport(Region region, Province province, District district,
                             LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                             Month month, ReportType reportType, String destinationDirectory) throws Exception{
        Report report = reportType.getReport();
        int connErrors = Datasource.MAX_RECONNECTS;
        this.report = null;

        while (this.report == null) {
            try {
                Datasource.openConnection();
                report.fillReport(region, province, district, llg, ward, censusUnit, year, month);
                this.report = report;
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

        ReportBuilder builder = new ReportBuilder();
        builder.generate(report, destinationDirectory);
    }

    public void generateMarkdown() throws IOException {
        ReportBuilder builder = new ReportBuilder();
        builder.generate(this.report);
    }
}
