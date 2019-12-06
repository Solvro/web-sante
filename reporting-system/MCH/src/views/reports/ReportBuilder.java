package views.reports;

import models.interfaces.Report;
import views.reports.interfaces.ReportPart;
import views.reports.report_parts.*;
import views.reports.resources.GraphFactory;


public class ReportBuilder {
    private ReportPart header;
    private ReportPart statistics;
    private ReportPart targets;
    private ReportPart needs;
    private ReportPart graph;
    private ReportPart related;

    public ReportBuilder() {
        header = new MdHeader();
        statistics = new MdStatistics();
        targets = new MdTargets();
        needs = new MdNeeds();
        graph = new MdGraph();
        related = new MdRelated();
    }

    public String generate(Report report, String path) {
        GraphFactory graphFactory = new GraphFactory(report.getGraph(), path);
        graphFactory.generateChartPng();

        String reportMd = getMdText(report);

        return reportMd;
    }

    private String getMdText(Report report) {
        StringBuilder mdReport = new StringBuilder();

        mdReport.append(header.generate(report));
        mdReport.append(statistics.generate(report));
        mdReport.append(targets.generate(report));
        mdReport.append("<div class=\"inline-blocks\">\t");
        mdReport.append(needs.generate(report));
        mdReport.append(graph.generate(report));
        mdReport.append("</div>");
        mdReport.append(related.generate(report));

        return mdReport.toString();
    }
}
