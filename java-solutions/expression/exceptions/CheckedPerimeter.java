package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedPerimeter extends BinaryOperations {

    protected CheckedPerimeter(Exp left, Exp right) {
        super("▯", left, right);
    }

    @Override
    protected int calculate(int evaluate, int evaluate1) {
        if (evaluate < 0 || evaluate1 < 0) {
            throw new EvaluateExpression("side < 0 <--");
        }
        if (evaluate == 0 && evaluate1 == 0) {
            return 0;
        }
        if (evaluate1 > Integer.MAX_VALUE / 2 - evaluate) {
            throw new EvaluateExpression("overflow " + evaluate + " ▯ " + evaluate1 + " <--");
        }
        return (evaluate + evaluate1) * 2;
    }
}
