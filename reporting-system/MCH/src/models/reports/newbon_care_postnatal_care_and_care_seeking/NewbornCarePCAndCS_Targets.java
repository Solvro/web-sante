package models.reports.newbon_care_postnatal_care_and_care_seeking;

import models.interfaces.Targets;

import java.util.ArrayList;

public class NewbornCarePCAndCS_Targets implements Targets {
    private ArrayList<String> targets;

    public NewbornCarePCAndCS_Targets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Postnatal care visits and care when sick exceeds 95%");
        targets.add("No sick newborn missed consultation by health worker");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
