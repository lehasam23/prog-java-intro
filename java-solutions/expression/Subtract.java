package expression;

public class Subtract extends BinaryOperations {
    public Subtract(Exp left, Exp right) {
        super("-", left, right);
    }

    @Override
    protected boolean leftParenthesis() {
        return false;
    }

    @Override
    protected boolean rightParenthesis() {
        return right instanceof Add || right instanceof Subtract;
    }

    @Override
    protected long calculate(long evaluate, long evaluate1) {
        return evaluate - evaluate1;
    }
}
