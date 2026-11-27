/**
 * Problem: Maximum Sum Subarray of Fixed Size K
 * Difficulty: Easy
 * Given an integer array nums and an integer k (1 <= k <= nums.length), return the
 * maximum sum of any contiguous subarray of length k.
 *
 * Approach: Fixed-Size Sliding Window
 * Explanation:
 * Compute the sum of the first k elements, then slide the window one step at a time by
 * adding nums[i] and subtracting nums[i - k], tracking the maximum sum encountered.
 *
 * Time Complexity: O(n) — each element enters and leaves the window once.
 * Space Complexity: O(1).
 * Edge Cases: k == nums.length, negative numbers in array.
 *
 * Sample Input:
 *   nums = [2, 1, 5, 1, 3, 2], k = 3
 * Sample Output:
 *   9  ([5, 1, 3])
 */
public class MaxSumSubarrayOfSizeK {
    public static int maxSum(int[] nums, int k) {
        if (nums == null || k <= 0 || k > nums.length) {
            throw new IllegalArgumentException("Invalid window size");
        }
        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        int maxSum = windowSum;
        for (int i = k; i < nums.length; i++) {
            windowSum += nums[i] - nums[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int ans = maxSum(new int[]{2, 1, 5, 1, 3, 2}, 3);
        assert ans == 9;
        assert maxSum(new int[]{-4, -1, -3, -2}, 2) == -4;
        System.out.println("MaxSumSubarrayOfSizeK -> " + ans);
    }
}
