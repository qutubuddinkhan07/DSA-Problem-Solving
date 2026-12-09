package gfg.sorting;

import java.util.ArrayList;
import java.util.List;

/*
 * @problem     GFG - Merge Sort
 * @link        https://www.geeksforgeeks.org/problems/merge-sort/1
 * @platform    gfg
 * @topic       sorting
 * @pattern     divide and conquer, recursion
 * @difficulty  medium
 * @solved      alone / hint / editorial
 * @date        2026-12-08
 * @revisit     yes / no
 * @learned
 *   - always O(n log n), even in the worst case: unlike quicksort it doesn't depend on a good pivot
 *   - not in place: merging needs O(n) extra space
 *   - mid = l + (r - l) / 2 avoids int overflow that (l + r) / 2 can cause
 *   - ArrayList<Integer> as temp works but boxes every int; an int[] is faster (same Big-O)
 */
public class MergeSort {

    // Sorts the whole array (convenience method; also handles an empty array)
    public void sort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    /*
     * Approach - Merge Sort (top-down)
     * Idea:   Split the range in half, sort each half recursively, then merge the two
     *         sorted halves into one sorted range.
     * Time:   O(n log n) in every case (best, average, worst)
     *         - halving the range each time gives log n levels of recursion
     *         - merging all ranges on one level touches every element once: O(n) per level
     *         - O(n) per level × log n levels = O(n log n)
     * Space:  O(n)
     *         - the temp list in merge(): one level of merges holds all n elements in total
     *         - plus O(log n) for the recursion stack, which is smaller, so O(n) overall
     */
    public void mergeSort(int[] arr, int l, int r) {
        if (l >= r) {
            return;                       // 0 or 1 element: already sorted
        }
        int mid = l + (r - l) / 2;
        mergeSort(arr, l, mid);
        mergeSort(arr, mid + 1, r);
        merge(arr, l, r, mid);
    }

    // ---------- helpers ----------

    /*
     * Merges the sorted ranges arr[low..mid] and arr[mid+1..high] into one sorted range.
     * Uses <= so equal elements keep their original order (merge sort is stable).
     */
    private void merge(int[] arr, int low, int high, int mid) {
        List<Integer> temp = new ArrayList<>();
        int left = low;
        int right = mid + 1;

        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                temp.add(arr[left++]);
            } else {
                temp.add(arr[right++]);
            }
        }

        while (left <= mid) {
            temp.add(arr[left++]);        // leftovers from the left half
        }

        while (right <= high) {
            temp.add(arr[right++]);       // leftovers from the right half
        }
        
        for (int i = low; i <= high; i++) {
            arr[i] = temp.get(i - low);   // copy back into the original range
        }
    }
}