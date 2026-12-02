package leetcode.arrays;

import java.util.ArrayList;
import java.util.List;

/*
 * @problem     LC 119 - Pascal's Triangle II
 * @link        https://leetcode.com/problems/pascals-triangle-ii/description/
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
public class PascalTriangleII {

    /*
     * Approach - nCr for each element
     * Idea:   The element at position i of row rowIndex is rowIndexCi.
     * Time:   O(n²)  - n + 1 elements × O(i) for each nCr
     * Space:  O(1) extra (the output list is not counted)
     */
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();

        for (int i = 0; i <= rowIndex; i++)
            row.add(ncr(rowIndex, i));

        return row;
    }

    /*
     * nCr = n! / (r! * (n - r)!) built step by step:
     *   res = res * (n - i) / (i + 1)   for i = 0 .. r-1
     * The division is always exact, because after step i, res = nC(i+1).
     */
    private int ncr(int row, int col) {
        long res = 1;
        for (int i = 0; i < col; i++)
            res = res * (row - i) / (i + 1);

        return (int) res;
    }
}
