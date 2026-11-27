import java.util.Arrays;

/**
 * Problem: Quick Sort
 * Sort an integer array in ascending order in-place using Quick Sort.
 *
 * Explanation:
 * Select a pivot (here using the Lomuto partition scheme with the middle element moved
 * to the end to mitigate already-sorted worst cases), partition elements <= pivot to the
 * left and > pivot to the right, then recursively sort both partitions.
 *
 * Time Complexity: O(n log n) average, O(n^2) worst case.
 * Space Complexity: O(log n) average recursion stack, O(n) worst case.
 *
 * Sample Input:
 *   arr = [10, 7, 8, 9, 1, 5]
 * Sample Output:
 *   [1, 5, 7, 8, 9, 10]
 */
public class QuickSort {
    public static void sort(int[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        quickSort(arr, 0, arr.length - 1);
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low >= high) {
            return;
        }
        int pivotIdx = partition(arr, low, high);
        quickSort(arr, low, pivotIdx - 1);
        quickSort(arr, pivotIdx + 1, high);
    }

    private static int partition(int[] arr, int low, int high) {
        int mid = low + (high - low) / 2;
        swap(arr, mid, high);
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(int[] arr, int a, int b) {
        int tmp = arr[a];
        arr[a] = arr[b];
        arr[b] = tmp;
    }

    public static void main(String[] args) {
        int[] arr = {10, 7, 8, 9, 1, 5};
        sort(arr);
        assert Arrays.equals(arr, new int[]{1, 5, 7, 8, 9, 10});
        System.out.println("QuickSort -> " + Arrays.toString(arr));
    }
}
