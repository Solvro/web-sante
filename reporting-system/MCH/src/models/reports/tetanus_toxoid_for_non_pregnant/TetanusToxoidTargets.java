package models.reports.tetanus_toxoid_for_non_pregnant;

import models.interfaces.Targets;

import java.util.ArrayList;

public class TetanusToxoidTargets implements Targets {
    private ArrayList<String> targets;

    public TetanusToxoidTargets() {
        ArrayList<String> targets = new ArrayList<>();
        targets.add("Coverage of TT vaccination of non-pregnant women exceeds 95%");
        targets.add("No women 15-45 is left without protection against tetanus");
        this.targets = targets;
    }

    @Override
    public ArrayList<String> getTargets() {
        return targets;
    }
}
