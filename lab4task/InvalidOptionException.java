package lab4task;

/**
 * Custom checked exception thrown when a user selects a menu option
 * outside the valid range.
 */
public class InvalidOptionException extends Exception {

    /**
     * Constructs a new InvalidOptionException with a default error message.
     */
    public InvalidOptionException() {
        super("Invalid menu option selected.");
    }

    /**
     * Constructs a new InvalidOptionException with a specific detail message.
     *
     * @param message the detail message explaining why the option is invalid
     */
    public InvalidOptionException(String message) {
        super(message);
    }
}