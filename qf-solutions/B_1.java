import java.util.Scanner;

public class B_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        int b = 710;
        int a = -b * 25000;
        for (int i = 0; i < n; i++) {
            System.out.println(a + i * b);
        }
    }
}
