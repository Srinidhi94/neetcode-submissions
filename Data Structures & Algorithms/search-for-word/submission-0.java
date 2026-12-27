class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        boolean[][] visited = new boolean[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == word.charAt(0)) {
                    if (checkWord(board, word, 0, r, c, visited)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private boolean checkWord(
        char[][] board, String word, int wordPtr, int r, int c, boolean[][] visited) {
        if (wordPtr == word.length()) {
            return true;
        }

        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
            || board[r][c] != word.charAt(wordPtr) || visited[r][c]) {
            return false;
        }

        visited[r][c] = true;
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        for (int[] dir : directions) {
            int nr = r + dir[0], nc = c + dir[1];
            if (checkWord(board, word, wordPtr + 1, nr, nc, visited)) {
                visited[r][c] = false;
                return true;
            }
        }

        visited[r][c] = false;
        return false;
    }
}
