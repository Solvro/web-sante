package models.objects.report_elements;

public class GeneralStatistics {
    protected String population;
    protected String area;
    protected String households;

    public GeneralStatistics(String population, String area, String households) {
        this.population = population;
        this.area = area;
        this.households = households;
    }

    public String getPopulation() {
        return population;
    }

    public String getArea() {
        return area;
    }

    public String getHouseholds() {
        return households;
    }

    //ToDo: Remove before release
    @Override
    public String toString() {
        return "GeneralStatistics{" +
                "population='" + population + '\'' +
                ", area='" + area + '\'' +
                ", households='" + households + '\'' +
                '}';
    }
}
