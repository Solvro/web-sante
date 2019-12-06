package views.reports.report_parts;

import models.interfaces.Graph;
import models.interfaces.Header;
import models.interfaces.Report;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;

public class MdGraph implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getGraph());
    }

    private String getMarkdown(Graph data) {
        String title = data.getTitle();

        return "<div class=\"block graph\">\n\n" +
                "**" + title + "**\n\n" +
                "<img src=\"./images/Graph.png\">\n\n" +
                "</div>";
    }
}
