class Solution {
    public void solve(char[][] board) {
        int rows = board.length, cols = board[0].length;
        boolean[][] visited = new boolean[rows][cols];

        for (int r = 0; r < rows; r++) {
            capture(board, r, 0, visited);
            capture(board, r, cols - 1, visited);
        }

        for (int c = 0; c < cols; c++) {
            capture(board, 0, c, visited);
            capture(board, rows - 1, c, visited);
        }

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

    private void capture(char[][] board, int r, int c, boolean[][] visited) {
        int rows = board.length, cols = board[0].length;
        if (r < 0 || c < 0 || r == rows || c == cols || visited[r][c] || board[r][c] != 'O') {
            return;
        }

        board[r][c] = 'T';
        visited[r][c] = true;

        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        for (int[] dir : directions) {
            int nr = r + dir[0], nc = c + dir[1];
            capture(board, nr, nc, visited);
        }
    }
}
