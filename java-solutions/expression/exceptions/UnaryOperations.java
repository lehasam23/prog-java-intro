package expression.exceptions;

import expression.Exp;

public abstract class UnaryOperations implements Exp {
    protected final Exp exp;
    protected final String operator;

    protected UnaryOperations(Exp exp, String operator) {
        this.exp = exp;
        this.operator = operator;
    }

    @Override
    public long evaluateL(long x, long y, long z) {
        return 0;
    }

    @Override
    public String toString() {
        return operator + "(" + exp.toString() + ")";
    }
}
