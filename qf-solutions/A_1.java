import java.util.Scanner;

public class A_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int n = input.nextInt();
        int rez;
        rez = 2 * (int) Math.ceil((double) (n - b) / (b - a)) + 1;
        System.out.println(rez);
    }
}
