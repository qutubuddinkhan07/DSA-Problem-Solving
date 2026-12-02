package leetcode.arrays;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/*
 * ALL-APPROACHES VERSION: every test runs bruteForce AND optimal.
 *
 * @problem     LC 48 - Rotate Image
 * @solution    leetcode.arrays.RotateImage
 * @approaches  bruteForce, optimal
 * @cases       example 3x3, example 4x4, 1x1, 2x2, rotating 4 times gives the original
 */
public class RotateImageApproachesTest {

    private final RotateImage sol = new RotateImage();

    // rotate methods return nothing but (void) and change the matrix -> Consumer<int[][]>
    private Map<String, Consumer<int[][]>> approaches() {
        return Map.of(
                "bruteForce", sol::bruteForce,
                "optimal", sol::optimal
        );
    }

    // Runs every approach on its OWN copy of the input and checks the result
    private void checkAll(int[][] input, int[][] expected) {
        approaches().forEach((name, fn) -> {
            int[][] matrix = deepCopy(input);    // fresh copy, so approaches don't affect each other
            fn.accept(matrix);
            assertArrayEquals(expected, matrix, name);
        });
    }

    // matrix.clone() is NOT enough for 2D arrays: it copies the outer array but shares the rows
    private int[][] deepCopy(int[][] matrix) {
        int[][] copy = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }

        return copy;
    }

    @Test
    void example1_3x3() {
        checkAll(
                new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}},
                new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}});
    }

    @Test
    void example2_4x4() {
        checkAll(new int[][]{{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}},
                new int[][]{{15, 13, 2, 5}, {14, 3, 4, 1}, {12, 6, 8, 9}, {16, 7, 10, 11}});
    }

    @Test
    void singleElement_1x1() {
        checkAll(new int[][]{{1}}, new int[][]{{1}});
    }

    @Test
    void smallest_2x2() {
        checkAll(new int[][]{{1, 2}, {3, 4}}, new int[][]{{3, 1}, {4, 2}});
    }

    @Test
    void fourRotationsGiveTheOriginal() {
        int[][] original = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        approaches().forEach((name, fn) -> {
            int[][] matrix = deepCopy(original);
            for (int k = 0; k < 4; k++) {
                fn.accept(matrix);
            }
            assertArrayEquals(original, matrix, name);
        });
    }
}
