package reports.report_elements;

import database.AdministrationLevelModels.*;
import database.Month;
import database.Year;
import reports.ReportType;

//ToDo: Add cluster
public class Header {
    String title;
    Region region;
    Province province;
    District district;
    LLG llg;
    Ward ward;
    CensusUnit censusUnit;
    /*CLUSTER*/
    Year year;
    Month month;

    public Header(String title, Region region, Province province, District district, LLG llg,
                  Ward ward, CensusUnit censusUnit, Year year, Month month) {
        this.title = title;
        this.region = region;
        this.province = province;
        this.district = district;
        this.llg = llg;
        this.ward = ward;
        this.censusUnit = censusUnit;
        this.year = year;
        this.month = month;
    }

    public String getTitle() {
        return title;
    }

    public Region getRegion() {
        return region;
    }

    public Province getProvince() {
        return province;
    }

    public District getDistrict() {
        return district;
    }

    public LLG getLlg() {
        return llg;
    }

    public Ward getWard() {
        return ward;
    }

    public CensusUnit getCensusUnit() {
        return censusUnit;
    }

    public Year getYear() {
        return year;
    }

    public Month getMonth() {
        return month;
    }

    @Override
    public String toString() {
        return "Header{" +
                "title='" + title + '\'' +
                ", region=" + region +
                ", province=" + province +
                ", district=" + district +
                ", llg=" + llg +
                ", ward=" + ward +
                ", censusUnit=" + censusUnit +
                ", year=" + year +
                ", month=" + month +
                '}';
    }
}
