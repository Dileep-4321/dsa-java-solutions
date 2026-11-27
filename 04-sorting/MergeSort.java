import java.util.Arrays;

/**
 * Problem: Merge Sort
 * Sort an integer array in ascending order using the divide-and-conquer Merge Sort algorithm.
 *
 * Explanation:
 * Recursively split the array into two halves until subarrays have size 1, then merge
 * adjacent sorted halves in linear time using a temporary buffer. Merge Sort is stable
 * and guarantees O(n log n) performance across all input distributions.
 *
 * Time Complexity: O(n log n) — best, average, and worst case.
 * Space Complexity: O(n) — auxiliary merge buffer + O(log n) recursion stack.
 *
 * Sample Input:
 *   arr = [38, 27, 43, 3, 9, 82, 10]
 * Sample Output:
 *   [3, 9, 10, 27, 38, 43, 82]
 */
public class MergeSort {
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        mergeSort(arr, new int[arr.length], 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);
        merge(arr, temp, left, mid, right);
    }

    private static void merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;
        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }
        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }
        System.arraycopy(temp, left, arr, left, right - left + 1);
    }

    public static void main(String[] args) {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        sort(arr);
        assert Arrays.equals(arr, new int[]{3, 9, 10, 27, 38, 43, 82});
        System.out.println("MergeSort -> " + Arrays.toString(arr));
    }
}
