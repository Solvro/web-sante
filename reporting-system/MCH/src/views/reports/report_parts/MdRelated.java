package views.reports.report_parts;

import models.interfaces.Related;
import models.interfaces.Report;
import models.objects.report_elements.SummaryList;
import models.reports.ReportType;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;

public class MdRelated implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getRelated());
    }

    private String getMarkdown(Related related) {
        ArrayList<SummaryList> relatedLists = related.getRelatedLists();
        ArrayList<ReportType> relatedReports = related.getRelatedReports();

        StringBuilder out = new StringBuilder();

        for(SummaryList list : relatedLists) {
            out.append(generateMdHref(list));
        }
        for (ReportType report : relatedReports) {
            out.append(generateMdHref(report));
        }

        return "<div class=\"related\"><br>\n" +
                out.toString() + "</div>";
    }

    private String generateMdHref(SummaryList list) {
        String listFile = list.getTitle()
                .toLowerCase()
                .replace(" ", "_")
                .replace(".", "_");

        return "\n[Generate list: " + list.getTitle() +
                "](./related/" + listFile + " \"" +
                list.getDescription() + "\")\n";
    }

    private String generateMdHref(ReportType report) {
        String title = report.getReport().getHeader().getTitle();

        //TODO: Change before release
        return "\n[Generate list: " + title +
                "](./related/" + "converted.txt" + " )\n";
    }
}
