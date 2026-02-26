package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.DivisionByZero;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedDivide extends BinaryOperations {

    public CheckedDivide(Exp left, Exp right) {
        super("/", left, right);
    }

    @Override
    protected int calculate(int evaluate, int evaluate1) {
        if (evaluate == Integer.MIN_VALUE && evaluate1 == -1) {
            throw new EvaluateExpression("overflow " + evaluate + " / " + evaluate1 + " <--");
        }
        if (evaluate1 == 0) throw new DivisionByZero("division by zero");
        return evaluate / evaluate1;
    }
}
