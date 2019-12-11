package models.objects.report_elements;

public class GraphTarget <T> {
    String title;
    T value;
    boolean above;

    public GraphTarget(String title, T value, boolean above) throws InvalidGraphTargetException{
        if (value instanceof Double || value instanceof Integer) {
            this.title = title;
            this.value = value;
            this.above = above;
        } else {
            throw new InvalidGraphTargetException("Invalid graph target format: " + value.toString());
        }
    }

    public String getTitle() {
        return title;
    }

    public T getValue() {
        return value;
    }

    public boolean isAbove() {
        return above;
    }

    //ToDo: Remove before release
    @Override
    public String toString() {
        return "GraphTarget{" +
                "title='" + title + '\'' +
                ", value=" + value +
                ", above=" + above +
                '}';
    }
}
