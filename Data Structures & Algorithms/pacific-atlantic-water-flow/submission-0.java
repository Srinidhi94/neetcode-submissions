class Solution {
    private int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        boolean[][] pac = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];

        for (int c = 0; c < cols; c++) {
            checkPath(0, c, pac, heights);
            checkPath(rows - 1, c, atl, heights);
        }

        for (int r = 0; r < rows; r++) {
            checkPath(r, 0, pac, heights);
            checkPath(r, cols - 1, atl, heights);
        }

        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (pac[r][c] && atl[r][c]) {
                    res.add(Arrays.asList(r, c));
                }
            }
        }

        return res;
    }

    private void checkPath(int r, int c, boolean[][] visited, int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        
        visited[r][c] = true;
        
        for (int[] dir : DIRECTIONS) {
            int nr = r + dir[0], nc = c + dir[1];

            if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && !visited[nr][nc] && heights[nr][nc] >= heights[r][c]) {
                checkPath(nr, nc, visited, heights);
            }
        }
    }
}
