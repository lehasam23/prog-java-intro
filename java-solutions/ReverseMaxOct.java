import java.io.IOException;
import java.util.Arrays;

public class ReverseMaxOct {
    public static void main(String[] args) throws IOException {
        MyScanner sc = new MyScanner(System.in);
        int initialCols = 2, initialRows = 2;
        int[][] matrix = new int[initialRows][initialCols];
        int rowCount = 0;
        int maxCountLine = 0;
        while (sc.hasNextLine()) {
            MyScanner sc2 = new MyScanner(sc.nextLine());
            if (rowCount == matrix.length) {
                matrix = Arrays.copyOf(matrix, (int) (matrix.length * 2.7));
            }
            int colsCount = 0;
            int[] newRow = new int[initialCols];
            while (sc2.hasNextInt()) {
                if (colsCount == newRow.length) {
                    newRow = Arrays.copyOf(newRow, (int) (newRow.length * 2.7));
                }
                newRow[colsCount] = (int) (sc2.nextIntOct());
                colsCount++;
            }
            if (maxCountLine < colsCount) {
                maxCountLine = colsCount;
            }
            matrix[rowCount] = Arrays.copyOf(newRow, colsCount);
            rowCount++;
            sc2.close();
        }

        matrix = Arrays.copyOf(matrix, rowCount);
        sc.close();

        int[] rowMaxs = new int[matrix.length];
        int[] colMaxs = new int[maxCountLine];

        Arrays.fill(rowMaxs, Integer.MIN_VALUE);
        Arrays.fill(colMaxs, Integer.MIN_VALUE);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                rowMaxs[i] = Math.max(rowMaxs[i], matrix[i][j]);
                colMaxs[j] = Math.max(colMaxs[j], matrix[i][j]);
            }
        }

        int[][] resultMatrix = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            resultMatrix[i] = new int[matrix[i].length];
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                resultMatrix[i][j] = Math.max(rowMaxs[i], colMaxs[j]);
            }
        }

        for (int[] ints : resultMatrix) {
            for (int anInt : ints) {
                System.out.print(Integer.toOctalString(anInt) + " ");
            }
            System.out.println();
        }
    }
}