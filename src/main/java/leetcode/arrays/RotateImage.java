package leetcode.arrays;

/*
 * @problem     LC 48 - Rotate Image
 * @link        https://leetcode.com/problems/rotate-image/
 * @platform    leetcode
 * @topic       arrays
 * @pattern     matrix, simulation
 * @difficulty  medium
 * @solved      alone
 * @date        2026-12-02
 * @revisit     no
 * @learned
 *   - rotating 90° clockwise: element (i, j) moves to (j, n - 1 - i)
 *   - in place: transpose, then reverse every row
 */
public class RotateImage {

    // LeetCode calls this one
    public void rotate(int[][] matrix) {
        // bruteForce(matrix);
        optimal(matrix);
    }

    /*
     * Approach 1 - Brute Force (extra matrix)
     * Idea:   Put each element (i, j) at (j, n - 1 - i) in a new matrix, then copy it back.
     * Time:   O(n²)  - every cell is visited twice
     * Space:  O(n²)  - the extra matrix (not allowed by the problem, but good to know)
     */
    public void bruteForce(int[][] matrix) {
        int n = matrix.length;
        int[][] rotated = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotated[j][n - 1 - i] = matrix[i][j];
            }
        }

//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n; j++) {
//                matrix[i][j] = rotated[i][j];
//            }
//        }

        for (int i = 0; i < n; i++) {
            System.arraycopy(rotated[i], 0, matrix[i], 0, n);
        }
    }

    /*
     * Approach 2 - Optimal (in place)
     * Idea:   Transpose (swap (i, j) with (j, i)), then reverse every row.
     * Time:   O(n²)
     * Space:  O(1)
     */
    public void optimal(int[][] matrix) {
        int n = matrix.length;

        // transpose: only the upper triangle (j > i), otherwise every pair is swapped back
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // reverse each row
        for (int[] row : matrix) {
            for (int left = 0, right = n - 1; left < right; left++, right--) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
            }
        }
    }
}
