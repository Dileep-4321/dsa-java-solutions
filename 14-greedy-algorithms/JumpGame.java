/**
 * Problem: Jump Game
 * Difficulty: Medium
 * Given an array nums where nums[i] represents the maximum jump length from index i,
 * return true if you can reach the last index starting from index 0.
 *
 * Approach: Greedy Farthest Reach Tracking
 * Explanation:
 * Track the farthest reachable index `maxReach` while scanning left to right. If the
 * current index i ever exceeds maxReach, index i is unreachable and we return false.
 * Otherwise update maxReach = max(maxReach, i + nums[i]).
 *
 * Time Complexity: O(n) — single linear pass.
 * Space Complexity: O(1) — constant auxiliary variable.
 * Edge Cases: Single element [0] (true), leading zero [0, 1] (false).
 *
 * Sample Input:
 *   nums = [2, 3, 1, 1, 4] -> true; [3, 2, 1, 0, 4] -> false
 * Sample Output:
 *   true, false
 */
public class JumpGame {
    public static boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) {
                return false;
            }
            maxReach = Math.max(maxReach, i + nums[i]);
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        assert canJump(new int[]{2, 3, 1, 1, 4});
        assert !canJump(new int[]{3, 2, 1, 0, 4});
        assert canJump(new int[]{0});
        System.out.println("JumpGame -> verified");
    }
}
