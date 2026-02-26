package expression.exceptions;
import expression.exceptions.ParserExceptions.*;
import expression.*;
import java.util.*;
import java.util.function.BiFunction;

public class ExpressionParser implements TripleParser {

    @Override
    public Exp parse(String source) {
        return new Parser(new StringSource(source)).parser();
    }

    private static class Parser extends BaseParser {
        private static final Set<Character> variables = new HashSet<>(Set.of(
                'x',
                'y',
                'z'
        ));

        private static final Map<String, BiFunction<Exp, Exp, Exp>> creator = new HashMap<>(Map.of(
                "+", CheckedAdd::new,
                "-", CheckedSubtract::new,
                "/", CheckedDivide::new,
                "*", CheckedMultiply::new,
                "◣", CheckedSquare::new,
                "▯", CheckedPerimeter::new
        ));

        public Parser(CharSource source) {
            super(source);
        }

        public Exp parser() {
            skipWhitespace();
            Exp res = parseSquarePerimeter();
            if (eof()) return res;
            if (Objects.equals(checkChar(), ')')) {
                throw new BracketsException("No opening bracket before closing bracket ')' on " +
                        getPosition() + " index. <--");
            }
            throw new InvalidExpressionException("Invalid character on '" + checkChar()
                    + "' " + (getPosition() - 1) + " index. <--");
        }

        private Exp parseSquarePerimeter() {
            Exp left = parserFirstOrder();
            while (true) {
                skipWhitespace();
                char currentChar = checkChar();
                if (!Objects.equals(currentChar, '◣') && !Objects.equals(currentChar, '▯')) return left;
                take(currentChar);
                left = creator.get(String.valueOf(currentChar)).apply(left, parserFirstOrder());
            }
        }

        private Exp parserFirstOrder() {
            Exp left = parserSecondOrder();
            while (true) {
                skipWhitespace();
                char currentChar = checkChar();
                if (!Objects.equals(currentChar, '-') && !Objects.equals(currentChar, '+')) return left;
                take(currentChar);
                left = creator.get(String.valueOf(currentChar)).apply(left, parserSecondOrder());
            }
        }

        private Exp parserSecondOrder() {
            Exp left = parserUnary();
            while (true) {
                skipWhitespace();
                char currentChar = checkChar();
                if (!Objects.equals(currentChar, '/') && !Objects.equals(currentChar, '*')) return left;
                take(currentChar);
                left = creator.get(String.valueOf(currentChar)).apply(left, parserUnary());
            }
        }

        private Exp parserUnary() {
            skipWhitespace();
            if (take('√')) return new CheckedSqrt(parserUnary());
            if (take('-')) return between('0', '9')
                    ? parserNumber(new StringBuilder("-")) : new CheckedNegate(parserUnary());
            if (between('a', 'z') || between('A', 'Z')) return parserVar();
            if (take('(')) {
                Exp argument = parseSquarePerimeter();
                if (!take(')'))
                    throw new BracketsException("Error in bracket sequence. Expected ')' on " +
                            getPosition() + " index. <--");
                return argument;
            }
            if (between('0', '9')) return parserNumber(new StringBuilder());
            throw new OperationException("Unexpected character '" + checkChar() +
                    "' on " + (getPosition() - 1) + " index. <--");
        }

        private Exp parserNumber(StringBuilder number) {
            while (between('0', '9')) {
                number.append(take());
            }
            String num = number.toString();
            if (num.charAt(0) == '-' && num.length() >= 11 && num.compareTo(String.valueOf(Integer.MIN_VALUE)) > 0
                    || num.charAt(0) != '-' && num.length() >= 10
                    && num.compareTo(String.valueOf(Integer.MAX_VALUE)) > 0) {
                throw new NumberFormatExceptions("overflow " + num + " <--");
            }
            return new Const(Integer.parseInt(num));
        }

        private Exp parserVar() {
            StringBuilder variableName = new StringBuilder();
            while (between('a', 'z') || between('A', 'Z') || between('0', '9')) {
                variableName.append(take());
            }
            String var = variableName.toString();
            if ("sqrt".equalsIgnoreCase(var)) {
                skipWhitespace();
                return new CheckedSqrt(parserUnary());
            }
            char lastSymbol = var.toLowerCase().charAt(variableName.length() - 1);
            if (!variables.contains(lastSymbol)) {
                throw new InvalidVariableException("Invalid variable id -> " + lastSymbol + " <-");
            }
            return new Variable(var);
        }
    }
}