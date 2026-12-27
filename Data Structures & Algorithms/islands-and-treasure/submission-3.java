class Solution {
    private final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    
    public void islandsAndTreasure(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == -1) {
                    visited[r][c] = true;
                } else if (grid[r][c] == 0) {
                    queue.add(new int[]{r, c});
                    visited[r][c] = true;
                }
            }
        }

        int distance = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                grid[cell[0]][cell[1]] = distance;

                for (int[] dir : DIRECTIONS) {
                    int nr = cell[0] + dir[0], nc = cell[1] + dir[1];

                    if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc] && grid[nr][nc] == Integer.MAX_VALUE) {
                        queue.add(new int[]{nr, nc});
                        visited[nr][nc] = true;
                    }
                }
            }

            distance++;
        }
    }
}
