package expression.exceptions.ParserExceptions;

public abstract class ParseException extends RuntimeException {

    protected ParseException(String message) {
        super(message);
    }
}
