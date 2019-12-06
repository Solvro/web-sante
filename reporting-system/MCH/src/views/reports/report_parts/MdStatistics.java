package views.reports.report_parts;

import models.interfaces.Header;
import models.interfaces.Report;
import models.interfaces.Statistics;
import models.objects.report_elements.Target;
import views.reports.interfaces.ReportPart;

import java.sql.SQLException;
import java.util.ArrayList;

public class MdStatistics implements ReportPart {

    @Override
    public String generate(Report data) {
        return getMarkdown(data.getStatistics());
    }

    private String getMarkdown(Statistics statistics) {
        String population = statistics.getGeneralStatistics().getPopulation();
        String area = statistics.getGeneralStatistics().getArea();
        String households = statistics.getGeneralStatistics().getHouseholds();

        ArrayList<Target> targets = statistics.getTargetPopulation();

        return "<div class=\"block statistics\">\n" +
                "\n" +
                "| GENERAL STATISTIC:      |     | TARGET POPULATION:             |    |\n" +
                "|-------------------------|-----|--------------------------------|----|\n" +
                "| Total population:       | " + population + " | " +
                ((targets.size() > 0)? targets.get(0).getName() + " | " +
                        targets.get(0).getValue() : " | ") + " |\n" +
                "| Total area:             | " + area + " | " +
                ((targets.size() > 1)? targets.get(1).getName() + " | " +
                        targets.get(1).getValue() : " | ") + " |\n" +
                "| Total no of households: | " + households + " | " +
                ((targets.size() > 2)? targets.get(2).getName() + " | " +
                        targets.get(2).getValue() : " | ") + " |\n" +
                "\n</div>\n\n";
    }
}
