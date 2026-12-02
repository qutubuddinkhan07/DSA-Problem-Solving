package leetcode.arrays;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * @problem     LC 119 - Pascal's Triangle II
 * @solution    leetcode.arrays.PascalTriangleII
 * @approaches  getRow, ncr (private helper, via reflection)
 * @cases       examples, row 0, row 1, max input (rowIndex = 33), nCr edge cases
 */
class PascalTriangleIITest {

    private final PascalTriangleII sol = new PascalTriangleII();

    // Calls the private method ncr(int, int) using reflection
    private int ncr(int n, int r) throws Exception {
        Method method = PascalTriangleII.class.getDeclaredMethod("ncr", int.class, int.class);
        method.setAccessible(true);                 // allow calling a private method
        return (int) method.invoke(sol, n, r);
    }

    // ---------- public method: what LeetCode checks ----------

    @Test
    void example1_rowIndex3() {
        assertEquals(List.of(1, 3, 3, 1), sol.getRow(3));
    }

    @Test
    void example2_rowIndex0() {
        assertEquals(List.of(1), sol.getRow(0));
    }

    @Test
    void example3_rowIndex1() {
        assertEquals(List.of(1, 1), sol.getRow(1));
    }

    @Test
    void maxInput_rowIndex33() {
        List<Integer> row = sol.getRow(33);
        assertEquals(34, row.size());
        assertEquals(1166803110, row.get(16));   // 33C16, the biggest value
        assertEquals(1, row.get(33));
    }

    // ---------- private helper: nCr on its own ----------

    @Test
    void ncr_chooseZeroIsOne() throws Exception {
        assertEquals(1, ncr(5, 0));
    }

    @Test
    void ncr_chooseAllIsOne() throws Exception {
        assertEquals(1, ncr(5, 5));
    }

    @Test
    void ncr_smallValues() throws Exception {
        assertEquals(5, ncr(5, 1));
        assertEquals(10, ncr(5, 2));
        assertEquals(120, ncr(10, 3));
    }
}