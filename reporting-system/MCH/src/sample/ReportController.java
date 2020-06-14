package sample;

import database.Datasource;
import database.PropertyLoader;
import database.reporting_period.Month;
import database.reporting_period.Year;
import models.interfaces.Report;
import models.objects.administration.*;
import models.reports.ReportType;
import views.reports.ReportBuilder;

import java.io.*;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Logger;

public class ReportController {
    Report report;
    public static final String uriNotFoundErrorMessage = "Uri of directory couldn't be get";
    public static String temporaryDirectoryPath = Paths.get(getAppDirectory(), "tmp").toString();
    public static String temporaryDirectoryResourcesPath = Paths.get(
          temporaryDirectoryPath, "resources").toString();

    public static String getAppDirectory() {
        URI appLocation;
        try {
            appLocation = ReportController.class.getProtectionDomain()
                                                .getCodeSource()
                                                .getLocation()
                                                .toURI();
        } catch (URISyntaxException uriError) {
            throw new Error(uriNotFoundErrorMessage);
        }

        return Paths.get(appLocation).getParent().toString();
    }

    public void exportReportToFile(Region region, Province province, District district,
                                   LLG llg, Ward ward, CensusUnit censusUnit, Year year,
                                   Month month, ReportType reportType,
                                   String destinationDirectory) throws Exception{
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

        saveReportToTemporaryDirectory(report);

        runPdfGenerator(destinationDirectory);
    }

    private void saveReportToTemporaryDirectory(Report report) throws IOException {
        ReportBuilder builder = new ReportBuilder();
        builder.generate(report);
    }

    private ArrayList<String> getCommandToGeneratePdf(String reportDestinationPath) {
        ArrayList<String> commands = new ArrayList<>(
                Arrays.asList(
                        PropertyLoader.getProperty("pdfGen.commandToRun").split(" ")
                )
        );
        commands.addAll(Arrays.asList("--in", temporaryDirectoryPath));
        commands.addAll(Arrays.asList("--out", reportDestinationPath));
        return commands;
    }

    public void runPdfGenerator(String reportDestinationPath) throws IOException {
        ProcessBuilder builder = new ProcessBuilder(
           getCommandToGeneratePdf(reportDestinationPath));
        builder.redirectErrorStream(true);
        builder.directory(new File(PropertyLoader.getProperty("pdfGen.location")));
        Process process = builder.start();

        BufferedReader out = new BufferedReader(
           new InputStreamReader(process.getInputStream()));
        String line = null;
        while ( (line = out.readLine()) != null) {
            Logger.getGlobal().info(line);
        }
    }

    public void generateMarkdown() throws IOException {
        ReportBuilder builder = new ReportBuilder();
        builder.generate(this.report);
    }
}
