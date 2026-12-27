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

            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }

        return false;
    }
}
