package expression.exceptions;


import expression.exceptions.ParserExceptions.InvalidExpressionException;

/**
 * @author Georgiy Korneev (kgeorgiy@kgeorgiy.info)
 */
public class BaseParser {
    private static final char END = '\0';
    protected final CharSource source;
    private char ch = 0xffff;
    private int index = 0;

    protected BaseParser(final CharSource source) {
        this.source = source;
        take();
    }

    protected char take() {
        final char result = ch;
        ch = source.hasNext() ? source.next() : END;
        index++;
        return result;
    }

    protected boolean test(final char expected) {
        return ch == expected;
    }

    protected boolean take(final char expected) {
        if (test(expected)) {
            take();
            return true;
        }
        return false;
    }

    protected void expect(final char expected) {
        if (!take(expected)) {
            throw error("Expected '" + expected + "', found '" + ch + "'");
        }
    }

    protected void expect(final String value) {
        for (final char c : value.toCharArray()) {
            expect(c);
        }
    }

    protected char checkChar() {
        return ch;
    }

    protected int getPosition() {
        return index;
    }

    protected boolean eof() {
        return take(END);
    }

    protected void skipWhitespace() {
        if (Character.isWhitespace(checkChar())) {
            take();
            skipWhitespace();
        }
    }

    protected InvalidExpressionException error(final String message) {
        return source.error(message);
    }

    protected boolean between(final char from, final char to) {
        return from <= ch && ch <= to;
    }
}
