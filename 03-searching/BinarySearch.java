import java.util.Arrays;

/**
 * Problem: Binary Search
 * Given an ascending sorted integer array nums and an integer target, return the
 * index of target if present, or -1 otherwise.
 *
 * Explanation:
 * Repeatedly compare target with the midpoint of the active search interval [low, high].
 * Discard the half that cannot contain target until found or the interval becomes empty.
 * Using low + (high - low) / 2 avoids integer overflow.
 *
 * Time Complexity: O(log n) — search space halves every iteration.
 * Space Complexity: O(1) — iterative constant space.
 *
 * Sample Input:
 *   nums = [-1, 0, 3, 5, 9, 12], target = 9
 * Sample Output:
 *   4
 */
public class BinarySearch {
    public static int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        int idx = search(nums, 9);
        assert idx == 4;
        assert search(nums, 2) == -1;
        System.out.println("BinarySearch(" + Arrays.toString(nums) + ", 9) -> " + idx);
    }
}
