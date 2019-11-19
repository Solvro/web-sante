package models.objects.report_elements;

public class Need {
    private String name;
    private String value;
    private String target;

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

    //ToDo: Remove before release
    @Override
    public String toString() {
        return "Need{" +
                "name='" + name + '\'' +
                ", value='" + value + '\'' +
                ", target='" + target + '\'' +
                '}';
    }
}
