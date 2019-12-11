package models.reports.skin_diseases;

import models.interfaces.Targets;

import java.util.ArrayList;

public class SkinDiseasesTargets implements Targets {
    private ArrayList<String> targets;

    public SkinDiseasesTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Prevalence of skin diseases in children below 5%");
        targets.add("No children with skin diseases who remains untreated");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
