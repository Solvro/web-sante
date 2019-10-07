module MCH {
    requires javafx.fxml;
    requires javafx.controls;
    requires java.sql;

    opens sample;
    opens database;
    opens reports;
}