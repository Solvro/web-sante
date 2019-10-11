package database;

public enum Year {
    _2018("2018", "1"),
    _2019("2019", "2"),
    _2020("2020", "3");

    private String label;
    private String code;

    Year(String label, String code){
        this.label = label;
        this.code = code;
    }
    /*public String  getLabel() {
        return label;
    }*/

    public String getCode() {
        return code;
    }

    public static String getYear(String code) {
        for (Year year: Year.values()) {
            if (year.getCode().equals(code)) {
                return year.toString();
            }
        }
        return "";
    }


    @Override
    public String toString() {
        return label;
    }
}