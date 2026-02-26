package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedNegate extends UnaryOperations{


    protected CheckedNegate(Exp exp) {
        super(exp, "-");
    }

    public int evaluate(int x) {
        if (-1 * exp.evaluate(x) == Integer.MIN_VALUE) {
            throw new EvaluateExpression("overflow in unary operation");
        }
        return -1 * exp.evaluate(x);
    }

    public int evaluate(int x, int y, int z) {
        if (-1 * exp.evaluate(x, y, z) == Integer.MIN_VALUE) {
            throw new EvaluateExpression("overflow in unary operation");
        }
        return -1 * exp.evaluate(x, y, z);
    }
}
