package database.AdministrationLevelModels;

public class CensusUnit {
    String name;
    String provinceCode;
    String districtCode;
    String llgCode;
    String wardCode;
    String censusCode;

    int households;
    int males;
    int females;
    int u18;
    int a18;
    int population;
    int k20;


    public CensusUnit(String name, String provinceCode, String districtCode, String llgCode,
                      String wardCode, String censusCode, int households, int males, int females,
                      int u18, int a18, int population, int k20) {
        this.name = name;
        this.provinceCode = provinceCode;
        this.districtCode = districtCode;
        this.llgCode = llgCode;
        this.wardCode = wardCode;
        this.censusCode = censusCode;
        this.households = households;
        this.males = males;
        this.females = females;
        this.u18 = u18;
        this.a18 = a18;
        this.population = population;
        this.k20 = k20;
    }

    public CensusUnit(String name, String provinceCode, String districtCode, String llgCode,
                      String wardCode, String censusCode) {
        this(name, provinceCode, districtCode, llgCode, wardCode, censusCode,
                0, 0, 0, 0, 0, 0, 0);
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

    public String getCensusCode() {
        return censusCode;
    }

    public int getHouseholds() {
        return households;
    }

    public int getMales() {
        return males;
    }

    public int getFemales() {
        return females;
    }

    public int getU18() {
        return u18;
    }

    public int getA18() {
        return a18;
    }

    public int getPopulation() {
        return population;
    }

    public int getK20() {
        return k20;
    }

    @Override
    public String toString() {
        return name;
    }
}
