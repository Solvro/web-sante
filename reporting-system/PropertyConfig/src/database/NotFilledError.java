package database;

public class NotFilledError extends Error {
    NotFilledError() {
        super("Program was unable to download data from server!");
    }
}
