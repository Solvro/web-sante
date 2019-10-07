package database.AdministrationLevelModels;

public class District {
    String name;
    String provinceCode;
    String districtCode;

    public District(String name, String provinceCode, String districtCode) {
        this.name = name;
        this.provinceCode = provinceCode;
        this.districtCode = districtCode;
    }

    public String getName() {
        return name;
    }

    public String getProvinceCode() {
        return provinceCode;
    }

    public String getDistrictCode() {
        return districtCode;
    }

    @Override
    public String toString() {
        return name;
    }
}
