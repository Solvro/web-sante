package models.objects.report_elements;

public class Action {
    String name;
    String value;
    String unit;

    public Action(String name, String value, String unit) {
        this.name = name;
        this.value = value;
        this.unit = unit;
    }

    public Action(String name, String value) {
        this(name, value, null);
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }
}
