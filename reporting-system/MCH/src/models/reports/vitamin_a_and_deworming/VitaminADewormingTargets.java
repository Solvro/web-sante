package models.reports.vitamin_a_and_deworming;

import models.interfaces.Targets;
import java.util.ArrayList;

public class VitaminADewormingTargets implements Targets {
    private ArrayList<String> targets;

    public VitaminADewormingTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Coverage of vitamin A supplementation and deworming exceeds 95%");
        targets.add("None of the children is missing vitamin A or Albendazohl");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
