import java.util.Arrays;

/**
 * Problem: Search in Rotated Sorted Array
 * Given a sorted integer array of distinct values that has been rotated at an unknown
 * pivot index, return the index of target if found, or -1 otherwise.
 *
 * Explanation:
 * In any [low, high] range of a rotated sorted array, at least one half ([low..mid] or
 * [mid..high]) is strictly sorted. Check which half is sorted, test whether target lies
 * within its bounds, and narrow the search accordingly.
 *
 * Time Complexity: O(log n) — binary search halves the range each step.
 * Space Complexity: O(1) — iterative pointers only.
 *
 * Sample Input:
 *   nums = [4, 5, 6, 7, 0, 1, 2], target = 0
 * Sample Output:
 *   4
 */
public class SearchInRotatedSortedArray {
    public static int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[low] <= nums[mid]) {
                if (target >= nums[low] && target < nums[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[high]) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int idx = search(nums, 0);
        assert idx == 4;
        assert search(nums, 3) == -1;
        System.out.println("SearchRotated(" + Arrays.toString(nums) + ", 0) -> " + idx);
    }
}
