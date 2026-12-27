class Solution {
    private static final int[][] directions = {
      {0, 1}, {1, 0}, {0, -1}, {-1, 0}  
    };

    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int maxArea = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c] && grid[r][c] == 1) {
                    maxArea = Math.max(maxArea, area(grid, r, c, visited));
                }
            }
        }

        return maxArea;
    }

    private int area(int[][] grid, int r, int c, boolean[][] visited) {
        int rows = grid.length;
        int cols = grid[0].length;
        int area = 1;
        visited[r][c] = true;

        for (int[] dir : directions) {
            int nr = r + dir[0], nc = c + dir[1];

            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc] && grid[nr][nc] == 1) {
                area += area(grid, nr, nc, visited);
            }
        }

        return area;
    }
}
