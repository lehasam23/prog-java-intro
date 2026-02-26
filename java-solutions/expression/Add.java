package expression;

public class Add extends BinaryOperations {
    public Add(Exp left, Exp right) {
        super("+", left, right);
    }

    @Override
    protected boolean leftParenthesis() {
        return false;
    }

    @Override
    protected boolean rightParenthesis() {
        return false;
    }

    @Override
    protected long calculate(long evaluate, long evaluate1) {
        return evaluate + evaluate1;
    }
}
