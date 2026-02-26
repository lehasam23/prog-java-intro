package game;

import java.util.Arrays;

public class RectangleBoard extends TicTacToeBoard {

    public RectangleBoard(int m, int n, int k, String field, int p) {
        super(m, n, k, field, p);
        this.cells = new Cell[m][n];
        for (Cell[] row : cells) {
            Arrays.fill(row, Cell.E);
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        int mx = Math.max(m, n);
        int width = String.valueOf(mx).length();
        sb.append(" ".repeat(width)).append(" ");
        for (int c = 0; c < n; c++) {
            sb.append(centring(String.valueOf(c + 1), width)).append(" ");
        }
        for (int r = 0; r < m; r++) {
            sb.append("\n");
            sb.append(centring(String.valueOf(r + 1), width)).append(" ");
            for (int c = 0; c < n; c++) {
                sb.append(centring(String.valueOf(SYMBOLS.get(cells[r][c])), width)).append(" ");
            }
        }
        return sb.toString();
    }

    @Override
    public boolean isValid(final Move move) {
        return isValidNew(move, n, m);
    }
}
