import java.util.Scanner;
import java.io.IOException;
import java.util.Arrays;

public class ReverseTransp {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int cols = 2, rows = 2;
        int[][] matrix = new int[rows][cols];
        int rowCount = 0;
        int maxCountLine = 0;
        while (sc.hasNextLine()) {
            Scanner sc2 = new Scanner(sc.nextLine());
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
            if (maxCountLine < colsCount) {
                maxCountLine = colsCount;
            }
            matrix[rowCount] = Arrays.copyOf(matrix[rowCount], colsCount);
            rowCount++;
            sc2.close();
        }
        matrix = Arrays.copyOf(matrix, rowCount);
        for (int i = 0; i < maxCountLine; i++) {
            for (int[] ints : matrix) {
                if (i < ints.length) {
                    if (ints[i] % 2 != 0) {
                        System.out.print(ints[i]);
                        System.out.print(' ');
                    }
                }
            }
           System.out.println();
       }
        sc.close();
    }
}