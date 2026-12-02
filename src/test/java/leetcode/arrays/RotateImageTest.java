package leetcode.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/*
 * EASY VERSION: one test per case, only checks rotate() (what LeetCode calls).
 *
 * @problem     LC 48 - Rotate Image
 * @solution    leetcode.arrays.RotateImage
 * @approaches  rotate
 * @cases       example 3x3, example 4x4, 1x1, 2x2
 */
class RotateImageTest {

    private final RotateImage sol = new RotateImage();

    @Test
    void example1_3x3() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] expected = {
                {7, 4, 1},
                {8, 5, 2},
                {9, 6, 3}
        };

        sol.rotate(matrix);                       // changes matrix in place, returns nothing

        assertArrayEquals(expected, matrix);
    }

    @Test
    void example2_4x4() {
        int[][] matrix = {
                {5, 1, 9, 11},
                {2, 4, 8, 10},
                {13, 3, 6, 7},
                {15, 14, 12, 16}
        };
        int[][] expected = {
                {15, 13, 2, 5},
                {14, 3, 4, 1},
                {12, 6, 8, 9},
                {16, 7, 10, 11}
        };

        sol.rotate(matrix);

        assertArrayEquals(expected, matrix);
    }

    @Test
    void singleElement_1x1() {
        int[][] matrix = {{1}};

        sol.rotate(matrix);

        assertArrayEquals(new int[][]{{1}}, matrix);
    }

    @Test
    void smallest_2x2() {
        int[][] matrix = {
                {1, 2},
                {3, 4}
        };
        int[][] expected = {
                {3, 1},
                {4, 2}
        };

        sol.rotate(matrix);

        assertArrayEquals(expected, matrix);
    }
}