package leetcode.arrays;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.function.IntFunction;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PascalTriangleTest {

    private final PascalTriangle sol = new PascalTriangle();

    // Every approach is listed here. so every checks all of them
    private Map<String, IntFunction<List<List<Integer>>>> approaches() {
        return Map.of(
                "bruteforce", sol::bruteForce,
                "botter", sol::better,
                "optimal", sol::optimal
        );
    }

    @Test
    void example1_fiveRows() {
        List<List<Integer>> expected = List.of(
                List.of(1),
                List.of(1, 1),
                List.of(1, 2, 1),
                List.of(1, 3, 3, 1),
                List.of(1, 4, 6, 4, 1));
        approaches().forEach((name, fn) -> assertEquals(expected, fn.apply(5), name));
    }

    @Test
    void example2_singleRow() {
        List<List<Integer>> expected = List.of(List.of(1));
        approaches().forEach((name, fn) -> assertEquals(expected, fn.apply(1), name));
    }

    @Test
    void twoRows() {
        List<List<Integer>> expected = List.of(List.of(1), List.of(1, 1));
        approaches().forEach((name, fn) -> assertEquals(expected, fn.apply(2), name));
    }

    @Test
    void maxInput_lastRowIsCorrect() {
        // numRows <= 30; the biggest value is 29C14 = 77558760
        approaches().forEach((name, fn) -> {
            List<List<Integer>> triangle = fn.apply(30);
            assertEquals(30, triangle.size(), name);
            assertEquals(77558760, triangle.get(29).get(14), name);
            assertEquals(1, triangle.get(29).get(29), name);
        });
    }

    @Test
    void allApproachesAgreeOnMaxInput() {
        List<List<Integer>> expected = sol.optimal(30);
        approaches().forEach((name, fn) -> assertEquals(expected, fn.apply(30), name));
    }
}