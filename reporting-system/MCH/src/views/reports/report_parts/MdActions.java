package views.reports.report_parts;

import models.interfaces.Actions;
import models.interfaces.Report;
import models.objects.report_elements.Action;
import views.reports.interfaces.ReportPart;

public class MdActions implements ReportPart {
    @Override
    public String generate(Report data) {
        return getMarkdown(data.getActions()) + getStyles();
    }

    private String getMarkdown(Actions actions) {
        String title = actions.getTitle();
        String comment = actions.getComment();
        String target = actions.getTarget();

        if (title == null) {
            title = "ACTIONS:";
        }
        if(comment == null) {
            comment = "";
        } else {
            comment = " *(" + comment + ")*";
        }
        if (target == null) {
            target = "";
        } else {
            target = "**(" + target + ")**";
        }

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
                "### " + title +" " + comment + "\n" +
                target + "\n" +
                "</div>\n\n" +
                "<div class=\"action\">\n\n" +
                table.toString() +
                "\n" +
                "</div>\n" +
                "</div>\n";
    }

    private String getStyles() {
        return "<style>" +
                ".actions .title h3 {\n" +
                "   margin: 0;\n" +
                "}\n" +
                ".actions .title em {\n" +
                "   font-weight: 200;\n" +
                "}\n" +
                ".actions thead {\n" +
                "   display: none;\n" +
                "}\n" +
                ".actions table tbody, .actions table tr  {\n" +
                "   width: 100%;\n" +
                "}\n" +
                ".actions table tr td:nth-child(1) {\n" +
                "   width: 90%;\n" +
                "   text-align: left;\n" +
                "}\n" +
                ".actions table tr td:nth-child(2) {\n" +
                "   white-space: nowrap;\n" +
                "}\n" +
                "</style\n";
    }

}
