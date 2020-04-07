package views.reports.report_parts;

import models.interfaces.Needs;
import models.interfaces.Report;
import models.objects.report_elements.Need;
import views.reports.interfaces.ReportPart;

public class MdNeeds implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getNeeds());
    }

    private String getMarkdown(Needs needs) {
        return "<div class=\"block\">\n" +
                "<div class=\"needs\">\n" +
                "\n" +
                "##### " + getTitle(needs) + "\n" +
                "\n" +
                getGeneralTarget(needs) +
                "\n" +
                getTableOfNeeds(needs) +
                "\n" +
                "</div>";
    }

    private String getTitle(Needs needs) {
        if (needs.getTitle() == null){
            return "NEEDS";
        } else {
            return needs.getTitle();
        }
    }

    private String getGeneralTarget(Needs needs) {
        if(needs.getGeneralTarget() != null) {
            return String.format("*(TARGET: %s )*\n", needs.getGeneralTarget());
        } else {
            return "";
        }
    }

    private String getTableOfNeeds(Needs needs) {
        StringBuilder targets = new StringBuilder();

        targets.append("|  |  |\n")
                .append("|--|--|\n");
        for (Need need : needs.getNeeds()) {
            String needTarget = "";
            if (need.getTarget() != null) {
                needTarget = String.format("*(%s)*".replaceAll(" ", "&nbsp"), need.getTarget());
            }

            targets.append(String.format("| %s %s | %s |\n", need.getName(), needTarget, need.getValue()));
        }

        return targets.toString();
    }
}
