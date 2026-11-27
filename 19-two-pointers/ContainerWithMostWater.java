/**
 * Problem: Container With Most Water
 * Difficulty: Medium
 * Given non-negative integers height[] where each represents a vertical line at index i,
 * find two lines that together with the x-axis hold the maximum area of water.
 *
 * Approach: Converging Two Pointers
 * Explanation:
 * Place left = 0 and right = n - 1. Compute area = min(h[left], h[right]) * (right - left).
 * Move the pointer at the shorter line inward, because moving the taller line can only
 * decrease width without ever increasing the limiting minimum height.
 *
 * Time Complexity: O(n) — pointers meet in n - 1 steps.
 * Space Complexity: O(1).
 * Edge Cases: Two elements only, equal heights, zeros in array.
 *
 * Sample Input:
 *   height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
 * Sample Output:
 *   49
 */
public class ContainerWithMostWater {
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;
        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            best = Math.max(best, area);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int ans = maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7});
        assert ans == 49;
        assert maxArea(new int[]{1, 1}) == 1;
        System.out.println("ContainerWithMostWater -> " + ans);
    }
}
