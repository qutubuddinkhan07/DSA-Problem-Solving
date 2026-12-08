package gfg.sorting;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/*
 * @problem     GFG - Merge Sort
 * @solution    gfg.sorting.MergeSort
 * @approaches  sort, mergeSort (range)
 * @cases       examples, duplicates, reverse sorted, already sorted, all equal, negatives,
 *              empty, single element, two elements, sorting only part of the array,
 *              random arrays compared with Arrays.sort
 */
class MergeSortTest {

    private final MergeSort sol = new MergeSort();

    // ---------- examples ----------

    @Test
    void example1() {
        int[] arr = {4, 1, 3, 9, 7};
        sol.sort(arr);                                    // sorts in place, returns nothing
        assertArrayEquals(new int[]{1, 3, 4, 7, 9}, arr);
    }

    @Test
    void example2_reverseSorted() {
        int[] arr = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
        sol.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, arr);
    }

    @Test
    void duplicates() {
        int[] arr = {3, 452, 6, 17, 3};
        sol.sort(arr);
        assertArrayEquals(new int[]{3, 3, 6, 17, 452}, arr);
    }

    // ---------- edge cases ----------

    @Test
    void alreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        sol.sort(arr);
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void allEqual() {
        int[] arr = {7, 7, 7, 7};
        sol.sort(arr);
        assertArrayEquals(new int[]{7, 7, 7, 7}, arr);
    }

    @Test
    void negativesAndZero() {
        int[] arr = {0, -5, 3, -1, -5, 2};
        sol.sort(arr);
        assertArrayEquals(new int[]{-5, -5, -1, 0, 2, 3}, arr);
    }

    @Test
    void emptyArray() {
        int[] arr = {};
        sol.sort(arr);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void singleElement() {
        int[] arr = {42};
        sol.sort(arr);
        assertArrayEquals(new int[]{42}, arr);
    }

    @Test
    void twoElements() {
        int[] arr = {2, 1};
        sol.sort(arr);
        assertArrayEquals(new int[]{1, 2}, arr);
    }

    @Test
    void sortsOnlyTheGivenRange() {
        int[] arr = {9, 5, 4, 3, 1};
        sol.mergeSort(arr, 1, 3);                         // only indexes 1..3
        assertArrayEquals(new int[]{9, 3, 4, 5, 1}, arr); // 9 and 1 untouched
    }

    // ---------- many random arrays, checked against Java's own sort ----------

    @Test
    void randomArraysMatchArraysSort() {
        Random random = new Random(42);                   // fixed seed: same arrays every run
        for (int round = 0; round < 100; round++) {
            int n = random.nextInt(200);                  // sizes 0..199
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = random.nextInt(2001) - 1000;     // values -1000..1000
            }
            int[] expected = arr.clone();
            Arrays.sort(expected);

            sol.sort(arr);

            assertArrayEquals(expected, arr, "round " + round + ", n = " + n);
        }
    }
}