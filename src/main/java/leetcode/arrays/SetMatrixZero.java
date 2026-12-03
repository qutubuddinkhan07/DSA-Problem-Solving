package leetcode.arrays;

/*
 * @problem     LC 73 - Set Matrix Zeroes
 * @link        https://leetcode.com/problems/set-matrix-zeroes/description/
 * @platform    leetcode
 * @topic       arrays
 * @pattern     simulation, combinatorics
 * @difficulty  easy                      (easy | medium | hard)
 * @solved      alone                     (alone | hint | editorial)
 * @date        2026-11-12
 * @revisit     no                        (yes = I struggled, solve again later)
 * @learned
 *   - first and last element of every row is 1
 *   - nCr in O(r) without factorials: res = res * (n - i) / (i + 1)
 */
public class SetMatrixZero {

    public void setZeroes(int[][] matrix) {
        bruteForce(matrix);
    }

    /*
     * Approach 1 - Brute Force
     * Idea:   Goes to every cell and marks -1 despite being marked -1
     * Time:   O(n³)  - (n*m) * (n+m) + (n*m)
     * Space:  O(1)
     */
    public void bruteForce(int[][] matrix) {
        if (matrix.length == 0)
            return;

        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    markRow(matrix, i, -1);
                    markCol(matrix, j, -1);
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == -1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }

    private void markRow(int[][] matrix, int row, int mark) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (matrix[row][i] != 0) {
                matrix[row][i] = mark;
            }
        }
    }

    private void markCol(int[][] matrix, int col, int mark) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            if (matrix[i][col] != 0) {
                matrix[i][col] = mark;
            }
        }
    }

    /*
     * Approach 2 - Better
     * Idea:   Build row & col tracking and fill them with 1 then check which row/col is having 1 then change that
     * Time:   O(2*n*m)  - (n*m) + (n * (n+m))
     * Space:  O(n) + O(m) - for row & col tracking
     */
    public void better(int[][] matrix) {
        int n = matrix.length;
        int[] row = new int[n];
        int[] col = new int[n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            if (row[i] == 1)
                markRow(matrix, i, 0);
            if (col[i] == 1)
                markCol(matrix, i, 0);
        }
    }

    /*
     * Approach 3 - Optimal
     * Idea:   Each cell = sum of the two cells directly above it.
     * Time:   O(n²)  - every cell is created once
     * Space:  O(1) extra
     */
    public void optimal(int[][] matrix) {
        // ...
    }
}