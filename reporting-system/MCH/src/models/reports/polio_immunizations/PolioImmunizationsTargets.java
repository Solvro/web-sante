package models.reports.polio_immunizations;

import models.interfaces.Targets;

import java.util.ArrayList;

public class PolioImmunizationsTargets implements Targets {
    private ArrayList<String> targets;

    PolioImmunizationsTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Coverage of all polio immunizations exceeds 95%");
        targets.add("No child misses polio vaccination at cluster level");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
