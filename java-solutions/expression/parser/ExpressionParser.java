package expression.parser;

import expression.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

public class ExpressionParser implements TripleParser {

    @Override
    public Exp parse(String source) {
        return new Parser(new StringSource(source)).parser();
    }

    private static class Parser extends BaseParser {
        private static final Map<String, BiFunction<Exp, Exp, Exp>> creator = new HashMap<>(Map.of(
                "+", Add::new,
                "-", Subtract::new,
                "/", Divide::new,
                "*", Multiply::new
        ));

        public Parser(CharSource source) {
            super(source);
        }

        public Exp parser() {
            skipWhitespace();
            Exp res = parserFirstOrder();
            if (eof()) {
                return res;
            }
            throw error("End of input");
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
            if (take('√')) return new Sqrt(parserUnary());
            if (take('-')) return between('0', '9')
                    ? parserNumber(new StringBuilder("-")) : new Negative(parserUnary());
            if (between('a', 'z') || between('A', 'Z')) return parserVar();
            if (take('(')) {
                Exp argument = parserFirstOrder();
                expect(')');
                return argument;
            }
            return parserNumber(new StringBuilder()) ;
        }

        private Exp parserNumber(StringBuilder number) {
            while (between('0', '9')) {
                number.append(take());
            }
            return new Const(Integer.parseInt(number.toString()));
        }

        private Exp parserVar() {
            StringBuilder variableName = new StringBuilder();
            while (between('a', 'z') || between('A', 'Z')) {
                variableName.append(take());
            }
            return new Variable(variableName.toString());
        }
    }
}