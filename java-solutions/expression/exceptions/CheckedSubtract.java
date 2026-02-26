package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedSubtract extends BinaryOperations {

    public CheckedSubtract(Exp left, Exp right) {
        super("-", left, right);
    }

    @Override
    protected int calculate(int evaluate, int evaluate1) {
        if (evaluate1 < 0 && evaluate > Integer.MAX_VALUE + evaluate1
                || evaluate1 > 0 && evaluate < Integer.MIN_VALUE + evaluate1) {
            throw new EvaluateExpression("overflow " + evaluate + " - " + evaluate1 + " <--");
        }
        return evaluate - evaluate1;
    }
}
