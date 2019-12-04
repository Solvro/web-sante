package models.reports;

public class InvalidResultSetException extends Exception {
    public InvalidResultSetException(String errorMessage) {
        super(errorMessage);
    }
}
