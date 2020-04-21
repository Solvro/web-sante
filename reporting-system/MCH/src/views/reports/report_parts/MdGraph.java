package views.reports.report_parts;

import models.interfaces.Report;
import views.reports.interfaces.ReportPart;

public class MdGraph implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown();
    }

    private String getMarkdown() {

        return "<div class=\"graph\">\n" +
                "<img src=\"./gui.resources/Graph.png\">\n" +
                "</div>\n" +
                "</div>\n";
    }
}
