class Solution {
    private final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        boolean[][] visited = new boolean[rows][cols];
        Queue<int[]> queue = new ArrayDeque<>();
        int freshFruits = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    freshFruits++;
                } else if (grid[r][c] == 2) {
                    queue.add(new int[] {r, c});
                    visited[r][c] = true;
                } else {
                    visited[r][c] = true;
                }
            }
        }

        int minutes = 0;
        while (!queue.isEmpty() && freshFruits > 0) {
            minutes++;
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                int row = cell[0], col = cell[1];

                for (int[] dir : DIRECTIONS) {
                    int nr = row + dir[0], nc = col + dir[1];

                    if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc]) {
                        freshFruits--;
                        queue.add(new int[] {nr, nc});
                        visited[nr][nc] = true;
                    }
                }
            }

        }

        return freshFruits == 0 ? minutes : -1;
    }
}
