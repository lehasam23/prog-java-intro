package expression;

public abstract class UnaryOperations implements Exp {

    protected final Exp exp;
    protected final String operator;

    public UnaryOperations(Exp exp, String operator) {
        this.exp = exp;
        this.operator = operator;
    }

    protected abstract int apply(int value);

    protected abstract long apply(long value);

    @Override
    public int evaluate(int x) {
        return apply(exp.evaluate(x));
    }

    @Override
    public long evaluateL(long x, long y, long z) {
        return apply(exp.evaluateL(x, y, z));
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return apply(exp.evaluate(x, y, z));
    }

    @Override
    public String toString() {
        return operator +  "(" + exp.toString() + ")";
    }
}
