package expression;

public class Variable extends AbstractValue {

    public Variable(String var) {
        super(var);
    }

    private char lastChar() {
        return var.charAt(var.length() - 1);
    }

    @Override
    public String toString() {
        return var;
    }

    @Override
    public String toMiniString() {
        return var;
    }

    @Override
    public int evaluate(int x) {
        return x;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        char ch = lastChar();
        return switch (ch) {
            case 'x' -> x;
            case 'y' -> y;
            case 'z' -> z;
            default -> throw new IllegalArgumentException("Unknown variable: " + ch);
        };
    }

    @Override
    public long evaluateL(long x, long y, long z) {
        char ch = lastChar();
        return switch (ch) {
            case 'x' -> x;
            case 'y' -> y;
            case 'z' -> z;
            default -> throw new IllegalArgumentException("Unknown variable: " + ch);
        };
    }
}