package leetcode.arrays;

import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class SetMatrixZeroTest {

    private final SetMatrixZero sol = new SetMatrixZero();

    // rotate methods return nothing but (void) and change the matrix -> Consumer<int[][]>
    private Map<String, Consumer<int[][]>> approaches() {
        return Map.of(
                "bruteForce", sol::bruteForce
                , "better", sol::better
//                ,"optimal", sol::optimal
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
        int[][] matrix = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int[][] expected = {{1, 0, 1}, {0, 0, 0}, {1, 0, 1}};
        checkAll(matrix, expected);
    }

    @Test
    void example2_noZero() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] expected = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        checkAll(matrix, expected);
    }

    @Test
    void zeroInFirstRow() {
        int[][] matrix = {
                {0, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] expected = {
                {0, 0, 0},
                {0, 5, 6},
                {0, 8, 9}
        };

        checkAll(matrix, expected);
    }

    @Test
    void zeroInFirstColumn() {
        int[][] matrix = {
                {1, 2, 3},
                {0, 5, 6},
                {7, 8, 9}
        };

        int[][] expected = {
                {0, 2, 3},
                {0, 0, 0},
                {0, 8, 9}
        };

        checkAll(matrix, expected);
    }

    @Test
    void multipleZeroes() {
        int[][] matrix = {
                {1, 2, 0},
                {4, 5, 6},
                {0, 8, 9}
        };

        int[][] expected = {
                {0, 0, 0},
                {0, 5, 0},
                {0, 0, 0}
        };

        checkAll(matrix, expected);
    }

    @Test
    void singleElementZero() {
        int[][] matrix = {{0}};
        int[][] expected = {{0}};

        checkAll(matrix, expected);
    }

    @Test
    void singleElementNonZero() {
        int[][] matrix = {{5}};
        int[][] expected = {{5}};

        checkAll(matrix, expected);
    }

    @Test
    void allZeroes() {
        int[][] matrix = {
                {0, 0},
                {0, 0}
        };

        int[][] expected = {
                {0, 0},
                {0, 0}
        };

        checkAll(matrix, expected);
    }

    @Test
    void zeroesInSameRowAndColumn() {
        int[][] matrix = {
                {1, 0, 3},
                {4, 5, 6},
                {7, 0, 9}
        };

        int[][] expected = {
                {0, 0, 0},
                {4, 0, 6},
                {0, 0, 0}
        };

        checkAll(matrix, expected);
    }
}