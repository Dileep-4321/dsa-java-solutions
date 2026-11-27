/**
 * Problem: Trapping Rain Water
 * Difficulty: Hard
 * Given n non-negative integers representing an elevation map where the width of each bar
 * is 1, compute how much water it can trap after raining.
 *
 * Approach: Optimal Two Pointers with Running Left/Right Maxima
 * Explanation:
 * Maintain left/right pointers and leftMax/rightMax. At each step, process the side with
 * the smaller height because its water level is guaranteed bounded by that side's running
 * maximum regardless of taller bars across the array.
 *
 * Time Complexity: O(n) — single linear convergence.
 * Space Complexity: O(1) — constant variables.
 * Edge Cases: Fewer than 3 bars (0), strictly monotonic elevations (0).
 *
 * Sample Input:
 *   height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
 * Sample Output:
 *   6
 */
public class TrappingRainWater {
    public static int trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;
        while (left < right) {
            if (height[left] <= height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        int ans = trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1});
        assert ans == 6;
        assert trap(new int[]{4, 2, 0, 3, 2, 5}) == 9;
        assert trap(new int[]{1, 2, 3}) == 0;
        System.out.println("TrappingRainWater -> " + ans);
    }
}
