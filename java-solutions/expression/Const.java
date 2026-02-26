package expression;

public class Const extends AbstractValue {
    private final long value;

    public Const(int value) {
        super(String.valueOf(value));
        this.value = value;
    }

    public Const(long value) {
        super(String.valueOf(value));
        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @Override
    public String toMiniString() {
        return String.valueOf(value);
    }

    @Override
    public int evaluate(int x) {
        return (int) value;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return (int) value;
    }

    @Override
    public long evaluateL(long x, long y, long z) {
        return value;
    }
}