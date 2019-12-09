package models.reports.primary_and_secondary_education;

import models.interfaces.Targets;

import java.util.ArrayList;

public class EducationTargets implements Targets {
    private ArrayList<String> targets;

    public EducationTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("All children (100%) are attending primary school");
        targets.add("At least 90% of children are attending secondary school");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
