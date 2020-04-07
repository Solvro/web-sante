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

        return "<div class=\"block\">\n" +
                "<div class=\"actions\">\n" +
                "\n" +
                "### " + title + " \n" +
                " \n" +
                comment + "\n" +
                " \n" +
                target + "\n" +
                "\n" +
                getActionsTable(actions) + "\n" +
                "\n" +
                "</div>\n" +
                "</div>\n";
    }

    private String getActionsTable(Actions actions) {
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
            table.append(String.format("| %s | %s%s |\n", action.getName(), action.getValue(), unit));
        }
        return table.toString();
    }
}
