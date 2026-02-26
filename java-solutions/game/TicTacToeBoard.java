package game;

import java.util.Map;

/**
 * @author Georgiy Korneev (kgeorgiy@kgeorgiy.info)
 */
public abstract class TicTacToeBoard implements Board, Position {
    protected static final Map<Cell, Character> SYMBOLS = Map.of(
            Cell.X, 'X',
            Cell.O, 'O',
            Cell.E, '.'
    );
    protected Cell[][] cells;
    protected Cell turn;
    protected final int m;
    protected final int n;
    protected final int k;
    protected final int p;
    protected final String field;
    private int count = 1;

    public TicTacToeBoard(int m, int n, int k, String field, int p) {
        this.m = m;
        this.n = n;
        this.k = k;
        this.field = field;
        this.p = p;
        turn = Cell.X;
    }

    @Override
    public Position getPosition() {
        return this;
    }

    @Override
    public Cell getCell() {
        return turn;
    }

    @Override
    public Result makeMove(final Move move) {
        if (!isValid(move)) {
            return Result.LOSE;
        }
        int row = move.getRow() - 1;
        int column = move.getColumn() - 1;
        cells[row][column] = move.getValue();
        int[][] directions = {
                {0, 1},
                {1, 0},
                {1, 1},
                {1, -1}
        };
        for (int[] dir : directions) {
            int count = 1;
            count += countDir(row, column, dir[0], dir[1]);
            count += countDir(row, column, -dir[0], -dir[1]);
            if (count >= k) {
                return Result.WIN;
            }
        }
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (cells[r][c] == Cell.E) {
                    turn = (turn == Cell.X) ? Cell.O : Cell.X;
                    return Result.UNKNOWN;
                }
            }
        }
        return Result.DRAW;

    }

    private int countDir(int row, int column, int dx, int dy) {
        int count = 0;
        int x = row + dx;
        int y = column + dy;
        while (x >= 0 && x < m && y >= 0 && y < n && cells[x][y] == turn) {
            count++;
            x += dx;
            y += dy;
        }
        return count;
    }

    public boolean isValidNew(final Move move, int n1, int  m1) {
        int row = move.getRow() - 1;
        int column = move.getColumn() - 1;
        int a = -m1 % 2;
        int b = -n1 % 2;
        boolean valid;
        if (count <= p) {
            valid = 0 <= row && row < m1
                    && 0 <= column && column < n1
                    && cells[row][column] == Cell.E
                    && turn == getCell() && row >= (m1 - a - 2 * count) / 2
                    && column >= (n1 - b - 2 * count) / 2
                    && row <= (m1 + a + 2 * count) / 2
                    && column <= (n1 + b + 2 * count) / 2;
        } else {
            valid = 0 <= row && row < m1
                    && 0 <= column && column < n1
                    && cells[row][column] == Cell.E
                    && turn == getCell();
        }
        if (valid) {
            count++;
        }
        return valid;
    }

    protected String centring(String string, int width) {
        int indent = width - string.length();
        int rightIndent = indent / 2;
        int leftIndent = indent - rightIndent;
        return " ".repeat(leftIndent) + string + " ".repeat(rightIndent);
    }
}