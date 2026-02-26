package expression.exceptions;

import expression.Exp;

public class Main {
    public static void main(String[] args) {
        expression.exceptions.ExpressionParser parser = new ExpressionParser();
        Exp expression = parser.parse("sqrt");
        System.out.println(expression);
    }
}
