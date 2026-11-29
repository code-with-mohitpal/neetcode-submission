class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;
        int start = 0;
        int end = m * n - 1;
        // int mid = start + (end - start) / 2;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            int row = mid / n;
            int col = mid % n;
            if (matrix[row][col] == target) {
                return true;
            }
            else if (target > matrix[row][col]) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
            // Update mid
            // mid = start + (end - start) / 2;
        }
        return false;
    }
}
