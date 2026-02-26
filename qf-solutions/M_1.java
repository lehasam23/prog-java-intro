import java.util.HashMap;
import java.util.Scanner;

public class M_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int ans[] = new int[t];
        for (int c = 0; c < t; c++) {
            int n = sc.nextInt();
            int a[] = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int rez = 0;
            HashMap<Integer, Integer> map = new HashMap<>();
            for (int j = n - 2; j > 0; j--) {
                map.put(a[j + 1], map.getOrDefault(a[j + 1], 0) + 1);
                for (int i = 0; i < j; i++) {
                    int b = 2 * a[j] - a[i];
                    rez += map.getOrDefault(b, 0);
                }
            }
            ans[c] = rez;
        }
        for (int i : ans) {
            System.out.println(i);
        }
    }
}
