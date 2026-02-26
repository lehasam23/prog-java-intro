import java.util.Scanner;

public class J_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            for (int j = 0; j < n; j++) {
                matrix[i][j] = line.charAt(j) - '0';
            }
        }
        int[][] rez = new int[n][n];
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] > 0) {
                    rez[i][j] = 1;
                    for (int k = j + 1; k < n; k++) {
                        matrix[i][k] = (matrix[i][k] - matrix[j][k] + 10) % 10;
                    }
                }
            }
        }
        for (int[] line: rez) {
            for (int sym : line) {
                System.out.print(sym);
            }
            System.out.println();
        }
        scanner.close();
    }
}
