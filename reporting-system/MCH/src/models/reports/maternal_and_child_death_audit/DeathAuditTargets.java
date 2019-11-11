package models.reports.maternal_and_child_death_audit;

import models.interfaces.Targets;

import java.util.ArrayList;

public class DeathAuditTargets implements Targets {
    private ArrayList<String> targets;

    public DeathAuditTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("No unaudited maternal and child deaths in all clusters");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
