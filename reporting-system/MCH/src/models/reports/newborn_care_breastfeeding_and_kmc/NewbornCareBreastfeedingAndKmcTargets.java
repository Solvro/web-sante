package models.reports.newborn_care_breastfeeding_and_kmc;

import models.interfaces.Targets;

import java.util.ArrayList;

public class NewbornCareBreastfeedingAndKmcTargets implements Targets {
    private ArrayList<String> targets;

    public NewbornCareBreastfeedingAndKmcTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Coverage of exclusive breastfeeding of newborns exceeds 95%");
        targets.add("No newborn with small weight misses kangaroo mother care");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
