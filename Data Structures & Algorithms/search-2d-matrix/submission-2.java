class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowsCount = matrix.length;
        int colsCount = matrix[0].length;

        int top = 0;
        int bottom = rowsCount * colsCount - 1;

        while (top <= bottom) {
            int mid = top + (bottom - top) / 2;

            int row =  mid / colsCount;
            int col = mid % colsCount;

            if (target > matrix[row][col]) {
                top = mid + 1;
            } else if (target < matrix[row][col]) {
                bottom = mid - 1;
            } else {
                return true;
            }
        }

        return false;
    }
}
