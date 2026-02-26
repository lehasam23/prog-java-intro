package expression;

import java.util.Objects;

public abstract class BinaryOperations implements Exp {
    private final String operator;
    protected final Exp left;
    protected final Exp right;

    protected BinaryOperations(String operator, Exp left, Exp right) {
        this.operator = operator;
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString() {
        return "(" + left.toString() + " " + operator + " " + right.toString() + ")";
    }

    @Override
    public String toMiniString() {
        return (leftParenthesis() ? "(" : "")
                + left.toMiniString() + (leftParenthesis() ? ")" : "")
                + " " + operator + " "
                + (rightParenthesis() ? "(" : "")
                + right.toMiniString()
                + (rightParenthesis() ? ")" : "");
    }

    protected abstract boolean leftParenthesis();

    protected abstract boolean rightParenthesis();

    @Override
    public int evaluate(int x) {
        return (int) calculate(left.evaluate(x), right.evaluate(x));
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return (int) calculate(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    @Override
    public long evaluateL(long x, long y, long z) {
        return calculate(left.evaluateL(x, y, z), right.evaluateL(x, y, z));
    }

    protected abstract long calculate(long evaluate, long evaluate1);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BinaryOperations that = (BinaryOperations) o;
        return Objects.equals(operator, that.operator)
                && Objects.equals(left, that.left)
                && Objects.equals(right, that.right);
    }

    @Override
    public int hashCode() {
        return Objects.hash(left, right, operator);
    }
}