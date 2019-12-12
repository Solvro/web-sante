package views.reports;

import models.interfaces.Report;
import views.reports.interfaces.ReportPart;
import views.reports.report_parts.*;
import views.reports.generators.GraphGenerator;
import views.reports.generators.ListsGenerator;


public class ReportBuilder {
    private ReportPart header;
    private ReportPart statistics;
    private ReportPart targets;
    private ReportPart needs;
    private ReportPart graph;
    private ReportPart actions;
    private ReportPart related;

    private GraphGenerator graphFactory;
    private ListsGenerator listsFactory;

    public ReportBuilder() {
        header = new MdHeader();
        statistics = new MdStatistics();
        targets = new MdTargets();
        needs = new MdNeeds();
        graph = new MdGraph();
        actions = new MdActions();
        related = new MdRelated();

        graphFactory = new GraphGenerator();
        listsFactory = new ListsGenerator();
    }

    public void generate(Report report, String path) {
        FileSupport fileSupport = new FileSupport();
        fileSupport.copyResourcesToPath(path);


        graphFactory.generateChartPng(report.getGraph(), path + "\\resources\\Graph.png");
        listsFactory.generateLists(report.getRelated().getRelatedLists(), path + "\\");

        String filename = path + "\\" + fileSupport.getFileName(report.getHeader().getTitle()) + ".md";
        fileSupport.printToFile(getMdText(report), filename);
    }

    private String getMdText(Report report) {
        return  header.generate(report) +
                statistics.generate(report) +
                targets.generate(report) +
                "<div class=\"inline-blocks\">\n" +
                needs.generate(report) +
                graph.generate(report) +
                "</div>" +
                actions.generate(report) +
                related.generate(report);
    }
}
