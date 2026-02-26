package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedMultiply extends BinaryOperations {

    public CheckedMultiply(Exp left, Exp right) {
        super("*", left, right);
    }

    @Override
    protected int calculate(int evaluate, int evaluate1) {
        if (evaluate > 0 && evaluate1 > 0 && Integer.MAX_VALUE / evaluate < evaluate1
                || evaluate < 0 && evaluate1 < 0 && Integer.MAX_VALUE / evaluate > evaluate1) {
            throw new EvaluateExpression("overflow " + evaluate + " * " + evaluate1 + " <--");
        }
        if (evaluate < 0 && evaluate1 > 0 && Integer.MIN_VALUE / evaluate1 > evaluate
                || evaluate > 0 && evaluate1 < 0 && Integer.MIN_VALUE / evaluate > evaluate1) {
            throw new EvaluateExpression("overflow " + evaluate + " * " + evaluate1 + " <--");
        }
        return evaluate * evaluate1;
    }
}
