import java.util.Arrays;

/**
 * Problem: Maximum Subarray (Kadane's Algorithm)
 * Given an integer array nums, find the contiguous subarray (containing at least
 * one number) which has the largest sum and return its sum.
 *
 * Explanation:
 * Maintain the best subarray sum ending at the current index (currentSum).
 * At each element, either extend the previous subarray (currentSum + num) or start
 * fresh at num. Track the global maximum seen so far.
 *
 * Time Complexity: O(n) — single linear scan.
 * Space Complexity: O(1) — constant auxiliary variables.
 *
 * Sample Input:
 *   nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Sample Output:
 *   6  (subarray [4, -1, 2, 1])
 */
public class MaximumSubarrayKadane {
    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int ans = maxSubArray(nums);
        assert ans == 6;
        assert maxSubArray(new int[]{-5, -2, -8}) == -2;
        System.out.println("Kadane Input: " + Arrays.toString(nums) + " -> Output: " + ans);
    }
}
