package expression;

public class Divide extends BinaryOperations {

    public Divide(Exp left, Exp right) {
        super("/", left, right);
    }

    @Override
    protected boolean leftParenthesis() {
        return left instanceof Add || left instanceof Subtract;
    }

    @Override
    protected boolean rightParenthesis() {
        return right instanceof Add
                || right instanceof Subtract
                || right instanceof Multiply
                || right instanceof Divide;
    }

    @Override
    protected long calculate(long evaluate, long evaluate1) {
        return evaluate / evaluate1;
    }
}
