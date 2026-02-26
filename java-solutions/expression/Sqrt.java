package expression;

public class Sqrt extends UnaryOperations {

    public Sqrt(Exp exp) {
        super(exp, "√");
    }


    @Override
    protected int apply(int value) {
        return (int) Math.sqrt(value);
    }

    @Override
    protected long apply(long value) {
        return (long) Math.sqrt(value);
    }
}