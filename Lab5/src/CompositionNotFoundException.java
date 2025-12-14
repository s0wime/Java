public class CompositionNotFoundException extends Exception {

    /**
     * Constructs a new CompositionNotFoundException with the specified detail message.
     *
     * @param message the detail message explaining what composition was not found
     */
    public CompositionNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new CompositionNotFoundException with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public CompositionNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
