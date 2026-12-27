class Solution {
    private static final int[][] directions = {
        {0, 1}, {1, 0}, {0, -1}, {-1, 0}
    };

    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c] && grid[r][c] == '1') {
                    captureIsland(grid, r, c, visited);
                    islands++;
                }
            }
        }
        
        return islands;
    }

    private void captureIsland(char[][] grid, int r, int c, boolean[][] visited) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{r, c});
        visited[r][c] = true;

        while (!queue.isEmpty()) {
            int[] node = queue.poll();

            for (int[] dir : directions) {
                int nr = node[0] + dir[0], nc = node[1] + dir[1];

                if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc] && grid[nr][nc] == '1') {
                    queue.add(new int[]{nr, nc});
                    visited[nr][nc] = true;
                }
            }
        }
    }
}
