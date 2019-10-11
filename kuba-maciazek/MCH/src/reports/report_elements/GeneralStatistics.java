package reports.report_elements;

import java.util.ArrayList;

public class GeneralStatistics {
    String population;
    String area;
    String households;

    public GeneralStatistics(String population, String area, String households) {
        this.population = population;
        this.area = area;
        this.households = households;
    }

    public ArrayList<GeneralStatistic> getGeneralStatistics() {
        ArrayList<GeneralStatistic> statistics = new ArrayList<>();
        statistics.add(new GeneralStatistic("Total population:", population));
        statistics.add(new GeneralStatistic("Total area:", area));
        statistics.add(new GeneralStatistic("Total no. of households:", households));
        return statistics;
    }

    @Override
    public String toString() {
        return "GeneralStatistics{" +
                "population='" + population + '\'' +
                ", area='" + area + '\'' +
                ", households='" + households + '\'' +
                '}';
    }

    public class GeneralStatistic {
        String name;
        String value;

        public GeneralStatistic(String name, String value) {
            this.name = name;
            this.value = value;
        }

        public String getName() {
            return name;
        }

        public String getValue() {
            return value;
        }
    }
}
