package reports.report_elements;

import java.util.ArrayList;

public class Goals {
    ArrayList<String> goals;

    public Goals() {
        this.goals = new ArrayList<>();
    }

    public void addGoal(String goal) {
        this.goals.add(goal);
    }

    public ArrayList<String> getGoals() {
        return goals;
    }
}
