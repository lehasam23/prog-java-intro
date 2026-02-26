package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedSquare extends BinaryOperations {

    protected CheckedSquare(Exp left, Exp right) {
        super("◣", left, right);
    }

    @Override
    protected int calculate(int evaluate, int evaluate1) {
        if (evaluate == 0 && evaluate1 == 0) {
            return 0;
        }
        if (evaluate == 0 && evaluate1 > 0 || evaluate > 0 && evaluate1 == 0) return 0;
        if (evaluate1 < 0 || evaluate < 0) {
            throw new EvaluateExpression("leg <= 0 <--");
        }
        if (Integer.MAX_VALUE / evaluate1 < evaluate / 2) {
            throw new EvaluateExpression("overflow " + evaluate + " ◣ " + evaluate1 + " <--");
        }
        if (evaluate % 2 == 0) {
            return evaluate / 2 * evaluate1;
        }
        if (evaluate1 % 2 == 0) {
            return evaluate1 / 2 * evaluate;
        }
        if (evaluate < evaluate1) {
            return (evaluate1 / 2) * evaluate + (evaluate / 2);
        } else {
            return ((evaluate) / 2) * evaluate1  + (evaluate1 / 2);
        }
    }
}
