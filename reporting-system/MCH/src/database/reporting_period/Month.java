package database.reporting_period;

public enum Month {
    JANUARY("January", "01"),
    FEBRUARY("February", "02"),
    MARCH("March", "03"),
    APRIL("April", "04"),
    MAY("May", "05"),
    JUNE("June", "06"),
    JULY("July", "07"),
    AUGUST("August", "08"),
    SEPTEMBER("September", "09"),
    OCTOBER("October", "10"),
    NOVEMBER("November", "11"),
    DECEMBER("December", "12");

    private String label;
    private String code;

    Month(String label, String code) {
        this.label = label;
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public  static String getMonth(String code) {
        for (Month month: Month.values()) {
            if (month.getCode().equals(code)) {
                return month.toString();
            }
        }
        return "";
    }

    @Override
    public String toString() {
        return label;
    }
}
