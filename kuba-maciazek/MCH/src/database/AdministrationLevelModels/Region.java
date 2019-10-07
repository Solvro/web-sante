package database.AdministrationLevelModels;

import java.util.ArrayList;

public class Region {
    String name;
    ArrayList<String> provinces;

    public Region(String name, ArrayList<String> provinces) {
        this.name = name;
        this.provinces = provinces;
    }

    public Region(String name) {
        this(name, new ArrayList<String>());
    }

    public String getName() {
        return name;
    }

    public ArrayList<String> getProvinces() {
        return provinces;
    }

    @Override
    public String toString() {
        return name;
    }
}
