package views.reports;

import models.interfaces.Header;
import models.interfaces.Report;
import views.reports.generators.GraphGenerator;
import views.reports.generators.ListsGenerator;
import views.reports.interfaces.ReportPart;
import views.reports.report_parts.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ReportBuilder {
    private ReportPart header;
    private ReportPart statistics;
    private ReportPart targets;
    private ReportPart needs;
    private ReportPart graph;
    private ReportPart actions;

    private GraphGenerator graphFactory;
    private ListsGenerator listsFactory;

    public ReportBuilder() {
        header = new MdHeader();
        statistics = new MdStatistics();
        targets = new MdTargets();
        needs = new MdNeeds();
        graph = new MdGraph();
        actions = new MdActions();

        graphFactory = new GraphGenerator();
        listsFactory = new ListsGenerator();
    }

    public void generate(Report report, String resourcesPath) throws IOException {
        FileSupport fileSupport = new FileSupport();

        File tempDirectory = new File(resourcesPath);
        if (Files.exists(Paths.get(resourcesPath))) {
            deleteDirectory(tempDirectory);
        }
        tempDirectory.mkdir();

        fileSupport.copyResourcesToPath(resourcesPath);

        graphFactory.generateChartPng(report.getGraph(), Paths.get(resourcesPath, "resources", "Graph.png").toString());
        listsFactory.generateLists(report.getRelated().getRelatedLists(), resourcesPath);

        String filename = fileSupport.getFileName(getFilename(report.getHeader())) + ".md";
        fileSupport.printToFile(getMdText(report), Paths.get(resourcesPath, filename).toString());
    }

    private String getMdText(Report report) {
        return  "<div id=\"_html\" class=\"markdown-body\">\n" +
                header.generate(report) +
                statistics.generate(report) +
                targets.generate(report) +
                needs.generate(report) +
                graph.generate(report) +
                actions.generate(report);
    }

    private String getFilename(Header header) {
        return String.format("base_%s_%s_%s",
                header.getYear(),
                header.getMonth(),
                header.getTitle());
    }

    private void deleteDirectory(File directoryToDelete) {
        File[] files = directoryToDelete.listFiles();
        if (files == null) {
            return;
        }

        for (File file : files) {
            if (file.isDirectory()) {
                deleteDirectory(file);
            }
            file.delete();
        }
    }
}
