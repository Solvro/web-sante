package views.reports.report_parts;

import models.interfaces.Graph;
import models.interfaces.Header;
import models.interfaces.Report;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;

public class MdGraph implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown();
    }

    private String getMarkdown() {

        return "<div class=\"block graph\">\n\n" +
                "<img src=\"./resources/Graph.png\">\n\n" +
                "</div>";
    }
}
