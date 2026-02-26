import java.io.IOException;
import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) throws IOException {
        MyScanner sc = new MyScanner(System.in);
        int cols = 2, rows = 2;
        int[][] matrix = new int[rows][cols];
        int rowCount = 0;
        while (sc.hasNextLine()) {
            MyScanner sc2 = new MyScanner(sc.nextLine());
            if (rowCount == matrix.length) {
                matrix = Arrays.copyOf(matrix, (int) (matrix.length * 2.7));
            }
            int colsCount = 0;
            matrix[rowCount] = new int[cols];
            while (sc2.hasNextInt()) {
                if (colsCount == matrix[rowCount].length) {
                    matrix[rowCount] = Arrays.copyOf(matrix[rowCount], (int) (matrix[rowCount].length * 2.7));
                }
                matrix[rowCount][colsCount] = sc2.nextInt();
                colsCount++;
            }
            matrix[rowCount] = Arrays.copyOf(matrix[rowCount], colsCount);
            rowCount++;
            sc2.close();
        }
        for (int i = rowCount - 1; i >= 0; i--) {
            for (int j = matrix[i].length - 1; j >= 0; j--) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}