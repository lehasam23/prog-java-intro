package expression;

public class Main {
    public static void main(String[] args) {
        String exp = new Divide(new Divide(new Const(10), new Const(2)), new Const(3)).toMiniString();
        System.out.println(exp);
    }
}
