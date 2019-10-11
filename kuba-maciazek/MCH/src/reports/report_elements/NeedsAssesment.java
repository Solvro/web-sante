package reports.report_elements;

import java.util.ArrayList;

public class NeedsAssesment {
    String title;
    String generalTarget;
    ArrayList<Need> needs;

    public NeedsAssesment(String title, String generalTarget) {
        this.title = title;
        this.generalTarget = generalTarget;
        this.needs = new ArrayList<>();
    }

    public NeedsAssesment(String title) {
        this(title, null);
    }

    public void addNeed (String name, String value, String target) {
        needs.add(new Need(name, value, target));
    }

    public void addNeed(String name, String value) {
        needs.add(new Need(name, value));
    }

    public ArrayList<Need> getNeeds() {
        return needs;
    }

    public String getTitle() {
        return title;
    }

    public String getGeneralTarget() {
        return generalTarget;
    }

    @Override
    public String toString() {
        return "NeedsAssesment{" +
                "title='" + title + '\'' +
                ", generalTarget='" + generalTarget + '\'' +
                ", needs=" + needs +
                '}';
    }

    public class Need {
        String name;
        String value;
        String target;

        public Need(String name, String value, String target) {
            this.name = name;
            this.value = value;
            this.target = target;
        }

        public Need(String name, String value) {
            this(name, value, null);
        }

        public String getName() {
            return name;
        }

        public String getValue() {
            return value;
        }

        public String getTarget() {
            return target;
        }

        @Override
        public String toString() {
            return "Need{" +
                    "name='" + name + '\'' +
                    ", value='" + value + '\'' +
                    ", target='" + target + '\'' +
                    '}';
        }
    }
}
