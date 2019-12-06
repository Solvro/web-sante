package views.reports;

import models.interfaces.Report;
import views.reports.interfaces.ReportPart;


public abstract class ReportBuilder {
    protected ReportPart header;
    protected ReportPart statistics;
    protected ReportPart targets;
    protected ReportPart needs;
    protected ReportPart graph;
    protected ReportPart related;


    public String generate(Report report) {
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
