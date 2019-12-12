package views.reports.report_parts;

import models.interfaces.Report;
import models.interfaces.Targets;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;

public class MdTargets implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getTargets());
    }

    private String getMarkdown(Targets data) {
        ArrayList<String> targetArray = data.getTargets();
        StringBuilder targets = new StringBuilder();

        for (int i = 1; i < targetArray.size(); i++) {

            targets.append("> **TARGET ").append((char)('A' + i - 1))
                    .append(":** ").append(targetArray.get(i));
            if(i != targetArray.size() - 1) {
                targets.append("<br>\n");
            }
        }

        return  "<div class=\"block\">\n\n " + targets + "\n\n</div>";
    }
}
