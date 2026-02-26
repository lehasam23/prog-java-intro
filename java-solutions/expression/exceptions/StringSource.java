package expression.exceptions;

import expression.exceptions.ParserExceptions.InvalidExpressionException;

/**
 * @author Georgiy Korneev (kgeorgiy@kgeorgiy.info)
 */
public class StringSource implements CharSource {
    private final String data;
    private int pos;

    public StringSource(final String data) {
        this.data = data;
    }

    @Override
    public boolean hasNext() {
        return pos < data.length();
    }

    @Override
    public char next() {
        return data.charAt(pos++);
    }

    @Override
    public char checkNext() {
        return data.charAt(pos + 1);
    }

    @Override
    public int getPosition() {
        return pos;
    }

    @Override
    public InvalidExpressionException error(final String message) {
        return new InvalidExpressionException(pos + ": " + message);
    }
}
