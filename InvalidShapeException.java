
public class InvalidShapeException extends RuntimeException {

    public InvalidShapeException(String message) {
        super(message); // pass the error message up to RuntimeException
    }
}
