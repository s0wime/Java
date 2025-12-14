public class DiscCapacityException extends Exception {

    /**
     * Constructs a new DiscCapacityException with the specified detail message.
     *
     * @param message the detail message explaining the capacity issue
     */
    public DiscCapacityException(String message) {
        super(message);
    }

    /**
     * Constructs a new DiscCapacityException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public DiscCapacityException(String message, Throwable cause) {
        super(message, cause);
    }
}
