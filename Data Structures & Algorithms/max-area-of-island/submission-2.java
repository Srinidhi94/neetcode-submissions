class Solution {
    private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int maxArea = 0;

        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == 1 && !visited[r][c])
                    maxArea = Math.max(maxArea, area(grid, visited, r, c));

        return maxArea;
    }

    private int area(int[][] grid, boolean[][] visited, int r, int c) {
        if (r < 0 || c < 0 || r == grid.length || c == grid[0].length || grid[r][c] == 0
            || visited[r][c])
            return 0;

        visited[r][c] = true; // mark before recursing
        int area = 1;
        for (int[] d : DIRS) area += area(grid, visited, r + d[0], c + d[1]);
        return area;
    }
}