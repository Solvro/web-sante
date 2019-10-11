package reports.report_elements;

import java.util.ArrayList;

public class TargetPopulation {
    ArrayList<PopulationTarget> targets;

    public TargetPopulation() {
        this.targets = new ArrayList<>();
    }

    public void addTarget(String name, String value) {
        targets.add(new PopulationTarget(name, value));
    }

    public ArrayList<PopulationTarget> getTargetPopulation() {
        return targets;
    }

    public class PopulationTarget {
        String name;
        String value;

        public PopulationTarget(String name, String value) {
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
