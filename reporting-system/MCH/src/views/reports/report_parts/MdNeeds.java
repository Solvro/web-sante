package views.reports.report_parts;

import models.interfaces.Header;
import models.interfaces.Needs;
import models.interfaces.Report;
import models.objects.report_elements.Need;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;

public class MdNeeds implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getNeeds());
    }

    private String getNeedsTable(ArrayList<Need> data) {
        StringBuilder targets = new StringBuilder();


        targets.append("|  |  |\n")
               .append("|--|--|\n");
        for (Need need : data) {
            String needTarget = (need.getTarget() != null? "*(" + need.getTarget() + ")*" : "");

            targets.append("| " + need.getName() +
                    " " + needTarget + " | " + need.getValue() + " |\n");
        }

        return targets.toString();
    }

    private String getMarkdown(Needs data) {
        String title = (data.getTitle() == null? "NEEDS" : data.getTitle());
        String generalTarget = ((data.getGeneralTarget() != null)? "*(TARGET: " + data.getGeneralTarget() + " )*\n" : "");
        String needs = getNeedsTable(data.getNeeds());

        return "<div class=\"block needs\">\n" +
                "<div class=\"title\">\n\n" +
                "##### " + title + ":\n" +
                generalTarget  +
                "</div>\n" +
                "<div class=\"body\">\n\n" +
                needs +
                "\n</div>\n" +
                "</div>";
    }
}
