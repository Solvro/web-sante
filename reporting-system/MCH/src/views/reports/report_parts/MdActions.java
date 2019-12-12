package views.reports.report_parts;

import models.interfaces.Actions;
import models.interfaces.Report;
import models.objects.report_elements.Action;
import views.reports.interfaces.ReportPart;

public class MdActions implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getActions());
    }

    private String getMarkdown(Actions actions) {
        String title = (actions.getTitle() == null? "ACTIONS:": actions.getTitle());
        String comment = (actions.getComment() == null? "": " *(" + actions.getComment() + ")*");
        String target = (actions.getTarget() == null? "": "**(TARGET: " + actions.getTarget() + ")**");


        StringBuilder table = new StringBuilder("| | |\n|--|--|\n");
        for(Action action : actions.getActions()) {
            String unit;
            if (action.getUnit() == null) {
                unit = "";
            } else if (action.getUnit().equals("%")) {
                unit = "%";
            } else {
                unit = " " + action.getUnit();
            }

            table.append("| ").append(action.getName())
                    .append(" | ").append(action.getValue())
                    .append(unit).append(" |\n");
        }


        return "<div class=\"block actions\">\n" +
                "<div class=\"title\">\n" +
                "\n" +
                "### " + title +" \n" + comment + "\n" +
                target + "\n" +
                "</div>\n\n" +
                "<div class=\"action\">\n\n" +
                table.toString() +
                "\n" +
                "</div>\n" +
                "</div>\n";
    }
}
