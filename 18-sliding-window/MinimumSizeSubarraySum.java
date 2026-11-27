/**
 * Problem: Minimum Size Subarray Sum
 * Difficulty: Medium
 * Given an array of positive integers nums and a positive integer target, return the
 * minimal length of a contiguous subarray whose sum is >= target, or 0 if none exists.
 *
 * Approach: Variable-Size Sliding Window
 * Explanation:
 * Expand the right pointer adding nums[right] to windowSum. Whenever windowSum >= target,
 * record the window length and shrink from the left until windowSum < target. Works in
 * O(n) because all values are strictly positive.
 *
 * Time Complexity: O(n) — both left and right pointers advance monotonically.
 * Space Complexity: O(1).
 * Edge Cases: No valid subarray (0), single element >= target (1).
 *
 * Sample Input:
 *   target = 7, nums = [2, 3, 1, 2, 4, 3]
 * Sample Output:
 *   2  ([4, 3])
 */
public class MinimumSizeSubarraySum {
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int sum = 0;
        int best = Integer.MAX_VALUE;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target) {
                best = Math.min(best, right - left + 1);
                sum -= nums[left++];
            }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        assert minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}) == 2;
        assert minSubArrayLen(100, new int[]{1, 2, 3}) == 0;
        assert minSubArrayLen(4, new int[]{1, 4, 4}) == 1;
        System.out.println("MinimumSizeSubarraySum -> verified");
    }
}
