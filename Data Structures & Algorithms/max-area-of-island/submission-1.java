class Solution {
    private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int maxArea = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!visited[r][c] && grid[r][c] == 1) {
                    maxArea = Math.max(maxArea, checkArea(grid, r, c, visited));
                }
            }
        }

        return maxArea;
    }

    private int checkArea(int[][] grid, int r, int c, boolean[][] visited) {
        int rows = grid.length;
        int cols = grid[0].length;
        int area = 0;

        if (r < 0 || c < 0 || r == rows || c == cols || grid[r][c] == 0 || visited[r][c]) {
            return area;
        }

        visited[r][c] = true;

        for (int[] dir : DIRECTIONS) {
            int nr = r + dir[0], nc = c + dir[1];
            area += checkArea(grid, nr, nc, visited);
        }

        return 1 + area;
    }
}
