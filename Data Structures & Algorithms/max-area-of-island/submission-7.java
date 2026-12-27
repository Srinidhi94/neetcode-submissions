class Solution {
    private final int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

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
        int rows = grid.length, cols = grid[0].length;
        int area = 1;

        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{r, c});
        visited[r][c] = true;

        while (!queue.isEmpty()) {
            int[] node = queue.poll();

            for (int[] dir : directions) {
                int nr = node[0] + dir[0], nc = node[1] + dir[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc] && grid[nr][nc] == 1) {
                    queue.add(new int[]{nr, nc});
                    visited[nr][nc] = true;
                    area++;
                }
            }
        }

        return area;
    }
}
