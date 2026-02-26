package expression;

public class Negative extends UnaryOperations {

    public Negative(Exp exp) {
        super(exp, "-");
    }


    @Override
    protected int apply(int value) {
        return -value;
    }

    @Override
    protected long apply(long value) {
        return -value;
    }
}
