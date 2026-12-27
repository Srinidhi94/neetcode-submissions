class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, HashSet<Character>> rowSet = new HashMap<>();
        HashMap<Integer, HashSet<Character>> colSet = new HashMap<>();
        HashMap<String, HashSet<Character>> gridSet = new HashMap<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    continue;
                }

                String gridKey = r / 3 + "," + c / 3;

                if (
                    rowSet.computeIfAbsent(r, v -> 
                        new HashSet<>()
                    ).contains(board[r][c])
                ||
                    colSet.computeIfAbsent(c, v ->
                        new HashSet<>()
                    ).contains(board[r][c])
                || gridSet.computeIfAbsent(gridKey, v -> 
                    new HashSet<>()
                    ).contains(board[r][c])
                ) {
                    return false;
                }

                rowSet.get(r).add(board[r][c]);
                colSet.get(c).add(board[r][c]);
                gridSet.get(gridKey).add(board[r][c]);
            }
        }

        return true;
    }
}
