package views.reports.report_parts;

import models.interfaces.Report;
import models.interfaces.Statistics;
import models.objects.report_elements.Target;
import views.reports.interfaces.ReportPart;

import java.util.ArrayList;
import java.util.Arrays;

public class MdStatistics implements ReportPart {

    @Override
    public String generate(Report data) {
        return getMarkdown(data.getStatistics());
    }

    private String getMarkdown(Statistics statistics) {
        String[] labels = new String[]{
                "| Total population: | %s | %s | %s |\n",
                "| Total area: | %s | %s | %s |\n",
                "| Total no of households: | %s | %s | %s |\n"
        };

        String[] populationStatistics = new String[labels.length];
        String[] populationStatisticsValues = new String[labels.length];
        String[] generalStatisticsValues = new String[]{
                statistics.getGeneralStatistics().getPopulation(),
                statistics.getGeneralStatistics().getArea(),
                statistics.getGeneralStatistics().getHouseholds()
        };

        ArrayList<Target> targets = statistics.getTargetPopulation();
        Arrays.fill(populationStatistics, "");
        Arrays.fill(populationStatisticsValues, "");

        for (Target target : targets) {
            populationStatistics[targets.indexOf(target)] = target.getName();
            populationStatisticsValues[targets.indexOf(target)] = target.getValue();
        }

        StringBuilder statisticsArray = new StringBuilder();
        for (int targetIndex = 0; targetIndex < labels.length; targetIndex++) {
            statisticsArray.append(String.format(
                    labels[targetIndex],
                    generalStatisticsValues[targetIndex],
                    populationStatistics[targetIndex],
                    populationStatisticsValues[targetIndex]));
        }

        return "<div class=\"block\">\n" +
                "<div class=\"statistics\">\n" +
                "\n" +
                "| GENERAL STATISTIC:      |     | TARGET POPULATION:             |    |\n" +
                "|:-----------------------:|:---:|:------------------------------:|:--:|\n" +
                statisticsArray.toString() +
                "\n" +
                "</div>\n" +
                "</div>\n";
    }
}
