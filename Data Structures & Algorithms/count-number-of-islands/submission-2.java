class Solution {
    private final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c] && grid[r][c] == '1') {
                    checkIsland(grid, r, c, visited);
                    islands++;
                }
            }
        }

        return islands;
    }

    private void checkIsland(char[][] grid, int row, int col, boolean[][] visited) {
        int rows = grid.length, cols = grid[0].length;

        Queue<int[]> queue = new ArrayDeque<>();
        visited[row][col] = true;
        queue.add(new int[] {row, col});

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();

            for (int[] dir : DIRECTIONS) {
                int nr = cell[0] + dir[0], nc = cell[1] + dir[1];

                if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc]
                    && grid[nr][nc] == '1') {
                    queue.add(new int[] {nr, nc});
                    visited[nr][nc] = true;
                }
            }
        }
    }
}
