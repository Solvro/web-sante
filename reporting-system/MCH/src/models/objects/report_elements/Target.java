package models.objects.report_elements;

public class Target {
    String name;
    String value;

    public Target(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
