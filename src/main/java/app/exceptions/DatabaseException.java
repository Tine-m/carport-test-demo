package app.exceptions;

public class DatabaseException extends Exception {

    public DatabaseException(String userMessage) {
        super(userMessage);
    }

    public DatabaseException(String userMessage, Throwable cause) {
        super(userMessage, cause);
    }
}
