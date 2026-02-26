package game;

public class RhomdBoard extends TicTacToeBoard {

    public RhomdBoard(int m, int n, int k, String field, int p) {
        super(m, n, k, field, p);
        int d = 2 * m - 1;
        int t = d;
        this.cells = new Cell[d][d];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = m - i - 1; j < t; j++) {
                cells[i][j] = Cell.E;
            }
            t -= 1;
        }
        t = d - 2;
        for (int i = m; i < d; i++) {
            for (int j = i - m + 1; j <= t; j++) {
                cells[i][j] = Cell.E;
            }
            t -= 1;
        }
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        int d = 2 * m - 1;
        int width = String.valueOf(d).length();
        sb.append(" ".repeat(width)).append(" ");
        for (int c = 0; c < d; c++) {
            sb.append(centring(String.valueOf(c + 1), width)).append(" ");
        }
        for (int r = 0; r < d; r++) {
            sb.append("\n");
            sb.append(centring(String.valueOf(r + 1), width)).append(" ");
            for (int c = 0; c < d; c++) {
                if (cells[r][c] != null) {
                    sb.append(centring(String.valueOf(SYMBOLS.get(cells[r][c])), width)).append(" ");
                } else {
                    sb.append(" ".repeat(width)).append(" ");
                }
            }
        }
        return sb.toString();
    }

    @Override
    public boolean isValid(final Move move) {
        return isValidNew(move, 2*n - 1, 2*m - 1);
    }
}
