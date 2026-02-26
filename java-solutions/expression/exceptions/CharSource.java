package expression.exceptions;

import expression.exceptions.ParserExceptions.InvalidExpressionException;

/**
 * @author Georgiy Korneev (kgeorgiy@kgeorgiy.info)
 */
public interface CharSource {
    boolean hasNext();
    char next();
    char checkNext();
    int getPosition();
    InvalidExpressionException error(String message);
}
