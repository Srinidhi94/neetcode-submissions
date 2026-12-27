class Solution {
    public void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;

        // 1. (Recursion) Capture unsurrounded regions
        for (int r = 0; r < rows; r++) {
            capture(board, r, 0);
            capture(board, r, cols - 1);
        }

        for (int c = 0; c < cols; c++) {
            capture(board, 0, c);
            capture(board, rows - 1, c);
        }

        // 2. Capture surrounded regions
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == 'T') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void capture(char[][] board, int r, int c) {
        int rows = board.length, cols = board[0].length;

        if (r < 0 || c < 0 || r == rows || c == cols || board[r][c] != 'O') {
            return;
        }

        board[r][c] = 'T';

        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        for (int[] dir : directions) {
            int nr = r + dir[0];
            int nc = c + dir[1];

            capture(board, nr, nc);
        }
    }
}
