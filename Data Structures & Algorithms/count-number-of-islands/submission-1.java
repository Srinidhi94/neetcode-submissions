class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int count = 0;
        
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '0' || visited[r][c]) {
                    continue;
                }

                Queue<int[]> queue = new ArrayDeque<>();
                queue.add(new int[]{r, c});
                visited[r][c] = true;
                count++;

                int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    for (int[] dir : directions) {
                        int nr = cell[0] + dir[0], nc = cell[1] + dir[1];
                        if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && grid[nr][nc] == '1' && !visited[nr][nc]) {
                            queue.add(new int[]{nr, nc});
                            visited[nr][nc] = true;
                        }
                    }
                }
            }
        }

        return count;
    }
}
