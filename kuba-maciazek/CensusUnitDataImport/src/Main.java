public class Main {
    /**
     * This program imports to data base data regarding administration level identification
     * codes, and details about each census unit.
     * Format of data in the source file is:
     * provinceCode.provinceName ; districtCode.districtName ; llgCode.llgName ;
     * wardCode.wardName ; censusCode.censusName ; householdsNumber ; malesPopulation ;
     * demalesPopulation ; underagedPopulation ; adultsPopulation ; population ; K20_p_Head
     */
    public static void main(String[] args) {
        String file = "CensusData.csv";
        Importer importer = new Importer();
        importer.importToDatabase(file);
    }
}
