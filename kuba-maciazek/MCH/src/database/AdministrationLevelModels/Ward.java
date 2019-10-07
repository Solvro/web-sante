package database.AdministrationLevelModels;

public class Ward {
    String name;
    String provinceCode;
    String districtCode;
    String llgCode;
    String wardCode;

    public Ward(String name, String provinceCode, String districtCode, String llgCode, String wardCode) {
        this.name = name;
        this.provinceCode = provinceCode;
        this.districtCode = districtCode;
        this.llgCode = llgCode;
        this.wardCode = wardCode;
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

    public String getLlgCode() {
        return llgCode;
    }

    public String getWardCode() {
        return wardCode;
    }

    @Override
    public String toString() {
        return name;
    }
}
