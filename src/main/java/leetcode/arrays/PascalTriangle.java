package leetcode.arrays;

import java.util.ArrayList;
import java.util.List;

/*
 * @problem     LC 118 - Pascal's Triangle
 * @link        https://leetcode.com/problems/pascals-triangle/
 * @platform    leetcode
 * @topic       arrays
 * @pattern     simulation, math
 * @difficulty  easy
 * @solved      alone
 * @date        2026-11-12
 * @revisit     no
 * @learned
 *   - first and last element of every row is 1
 *   - the value at (row, col) is rowCcol, so a whole row can be built from nCr
 *   - nCr in O(r) without factorials: res = res * (n - i) / (i + 1)
 *   - next value in a row from the previous one: next = prev * (row - col) / col
 */
public class PascalTriangle {

    /*
     * Approach 1 - Brute Force
     * Idea:   Every cell (row, col) is rowCcol, so compute nCr for each cell on its own.
     * Time:   O(n³)  - n rows × up to n cells × O(col) to compute each nCr
     * Space:  O(1) extra (the output list is not counted)
     */
    public List<List<Integer>> bruteForce(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int row = 0; row < numRows; row++) {
            List<Integer> current = new ArrayList<>();
            for (int col = 0; col <= row; col++) {
                current.add((int) nCr(row, col));
            }
            triangle.add(current);
        }
        return triangle;
    }

    /*
     * Approach 2 - Better
     * Idea:   Build each row left to right from the previous value:
     *         next = prev * (row - col) / col, starting from 1.
     * Time:   O(n²)  - each cell computed once in O(1)
     * Space:  O(1) extra
     */
    public List<List<Integer>> better(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int row = 1; row <= numRows; row++) {
            triangle.add(generateRow(row));
        }
        return triangle;
    }

    /*
     * Approach 3 - Optimal
     * Idea:   Each cell is the sum of the two cells directly above it;
     *         the first and last cell of every row is 1.
     * Time:   O(n²)  - every cell is created once
     * Space:  O(1) extra
     */
    public List<List<Integer>> optimal(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int row = 0; row < numRows; row++) {
            List<Integer> current = new ArrayList<>();
            for (int col = 0; col <= row; col++) {
                if (col == 0 || col == row) {
                    current.add(1);
                } else {
                    List<Integer> above = triangle.get(row - 1);
                    current.add(above.get(col - 1) + above.get(col));
                }
            }
            triangle.add(current);
        }
        return triangle;
    }

    // ---------- helpers ----------

    /* nCr = n! / (r! * (n - r)!) computed in O(r) without overflowing factorials */
    private long nCr(int n, int r) {
        long res = 1;
        for (int i = 0; i < r; i++) {
            res = res * (n - i) / (i + 1);
        }
        return res;
    }

    /* Row number `row` (1-based) of the triangle, built from the previous value */
    private List<Integer> generateRow(int row) {
        List<Integer> current = new ArrayList<>();
        long value = 1;
        current.add((int) value);
        for (int col = 1; col < row; col++) {
            value = value * (row - col) / col;
            current.add((int) value);
        }
        return current;
    }
}