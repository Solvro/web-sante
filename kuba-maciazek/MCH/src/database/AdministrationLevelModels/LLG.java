package database.AdministrationLevelModels;

public class LLG {
    String name;
    String provinceCode;
    String districtCode;
    String llgCode;

    public LLG(String name, String provinceCode, String districtCode, String llgCode) {
        this.name = name;
        this.provinceCode = provinceCode;
        this.districtCode = districtCode;
        this.llgCode = llgCode;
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

    @Override
    public String toString() {
        return name;
    }
}
