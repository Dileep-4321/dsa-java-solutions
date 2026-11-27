import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Largest Rectangle in Histogram
 * Difficulty: Hard
 * Given an array of non-negative integers heights[] representing histogram bar heights
 * where each bar has width 1, return the area of the largest rectangle in the histogram.
 *
 * Approach: Monotonic Increasing Stack
 * Explanation:
 * Maintain a stack of indices with strictly increasing bar heights. When encountering a bar
 * shorter than heights[stack.peek()] (or sentinel height 0 at i == n), pop the taller bar
 * and compute its maximal width bounded by the new stack top on the left and i on the right.
 *
 * Time Complexity: O(n) — each bar index is pushed and popped once.
 * Space Complexity: O(n) — monotonic stack.
 * Edge Cases: Single bar, strictly increasing bars, all zero heights.
 *
 * Sample Input:
 *   heights = [2, 1, 5, 6, 2, 3]
 * Sample Output:
 *   10
 */
public class LargestRectangleInHistogram {
    public static int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;
        int n = heights.length;
        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, h * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    public static void main(String[] args) {
        int ans = largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3});
        assert ans == 10;
        assert largestRectangleArea(new int[]{2, 4}) == 4;
        assert largestRectangleArea(new int[]{0, 0}) == 0;
        System.out.println("LargestRectangleInHistogram -> " + ans);
    }
}
