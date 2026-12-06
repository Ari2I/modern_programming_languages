package practice_8.speedcalculator.exception;

public class InvalidTripException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public InvalidTripException(String message) {
        super(message);
    }
}
