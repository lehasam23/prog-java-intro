package expression.parser;

import expression.Exp;

public class Main {
    public static void main(String[] args) {
        ExpressionParser parser = new ExpressionParser();
        Exp expression = parser.parse("x * (x - 2)*x + 1");
        System.out.println(expression);
    }
}
