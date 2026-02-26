package expression.exceptions;

import expression.Exp;
import expression.exceptions.ParserExceptions.EvaluateExpression;

public class CheckedSqrt extends UnaryOperations{

    protected CheckedSqrt(Exp exp) {
        super(exp, "√");
    }

    private int sqrt(int x) {
        if (x == 0) {
            return 0;
        }
        int left = 1;
        int right = x;
        int mid;
        while (left <= right) {
            mid = left + (right - left) / 2;
            if (mid > x / mid) {
                right = mid - 1;
            } else {
                if ((mid + 1) > x / (mid + 1)) {
                    return mid;
                }
                left = mid + 1;
            }
        }
        return right;
    }

    @Override
    public int evaluate(int x) {
        if (exp.evaluate(x) < 0) {
            throw new EvaluateExpression("root of a negative number " + exp.evaluate(x) + " <--");
        }
        return sqrt(exp.evaluate(x));
    }

    @Override
    public int evaluate(int x, int y, int z) {
        if (exp.evaluate(x, y, z) < 0) {
            throw new EvaluateExpression("root of a negative number " + exp.evaluate(x, y, z) + " <--");
        }
        return sqrt(exp.evaluate(x, y, z));
    }
}
