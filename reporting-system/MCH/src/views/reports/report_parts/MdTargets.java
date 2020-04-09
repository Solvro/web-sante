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

        for (int targetIndex = 1; targetIndex < targetArray.size(); targetIndex++) {
            char targetLetter = (char)('A' + targetIndex - 1);
            targets.append(String.format("> **TARGET %s:** %s",
                    targetLetter,
                    targetArray.get(targetIndex)));

            if(targetIndex < targetArray.size() - 1) {
                targets.append("<br>\n");
            }
        }

        return  "\n<div class=\"block report-targets\">\n\n " + targets.toString() + "\n\n</div>\n";
    }
}
