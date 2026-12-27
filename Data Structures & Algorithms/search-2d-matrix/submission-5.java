class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rowCount = matrix.length;
        int colCount = matrix[0].length;

        int l = 0;
        int r = rowCount * colCount - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            int row = mid / colCount;
            int col = mid % colCount;

            if (target < matrix[row][col]) {
                r = mid - 1;
            } else if (target > matrix[row][col]) {
                l = mid + 1;
            } else {
                return true;
            }
        }

        return false;
    }
}
