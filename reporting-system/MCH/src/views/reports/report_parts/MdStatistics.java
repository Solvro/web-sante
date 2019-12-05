package views.reports.report_parts;

import models.objects.report_elements.Target;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;
import java.util.Arrays;

public class MdStatistics extends AbstractReportPart {

    @Override
    public String generate(String data) {
        ArrayList<String> headerParts = getHeaderParts(data, "STATISTICS:", "TARGETS:");

        return getMarkdown(headerParts);
    }

    private String getMarkdown(ArrayList<String> data) {
        String population = getValue(data, 1, "population: ");
        String area = getValue(data, 2, "area: ");
        String households = getValue(data, 3, "households: ");

        ArrayList<String[]> targets = new ArrayList<>();
        for (int i = 4; i < data.size(); i++) {
            String name = getName(data, i);
            String value = getValue(data, i, name + ": ");

            targets.add(new String[]{name, value});
        }

        return "<div class=\"block statistics\">\n" +
                "\n" +
                "| GENERAL STATISTIC:      |     | TARGET POPULATION:             |    |\n" +
                "|-------------------------|-----|--------------------------------|----|\n" +
                "| Total population:       | " + population + " | " +
                ((targets.size() > 0)? targets.get(0)[0] + " | " + targets.get(0)[1] : " | ") + " |\n" +
                "| Total area:             | " + area + " | " +
                ((targets.size() > 1)? targets.get(1)[0] + " | " + targets.get(1)[1] : " | ") + " |\n" +
                "| Total no of households: | " + households + " | " +
                ((targets.size() > 2)? targets.get(2)[0] + " | " + targets.get(2)[1] : " | ") + " |\n" +
                "\n</div>\n\n";
    }
}
