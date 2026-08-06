class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;

        int low = 0;
        int high = rows - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            // Find the column index of the maximum element in the middle row
            int maxCol = 0;
            for (int j = 1; j < cols; j++) {
                if (mat[mid][j] > mat[mid][maxCol]) {
                    maxCol = j;
                }
            }

            // Compare the maximum element with the element below it
            if (mat[mid][maxCol] > mat[mid + 1][maxCol]) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        // Find the maximum element in the final row
        int maxCol = 0;
        for (int j = 1; j < cols; j++) {
            if (mat[low][j] > mat[low][maxCol]) {
                maxCol = j;
            }
        }

        return new int[]{low, maxCol};
    }
}