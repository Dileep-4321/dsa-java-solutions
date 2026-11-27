/**
 * Problem: 0/1 Knapsack
 * Given n items with weights[] and values[], and a knapsack of capacity W, determine the
 * maximum total value achievable without exceeding capacity W (each item used at most once).
 *
 * Explanation:
 * Use space-optimized 1D dynamic programming where dp[w] holds the maximum value achievable
 * with capacity w. Iterate items in the outer loop and capacities backwards from W down to
 * weights[i] so each item is considered at most once per state.
 *
 * Time Complexity: O(n * W) — nested loop over items and capacity.
 * Space Complexity: O(W) — 1D DP array of size W + 1.
 *
 * Sample Input:
 *   weights = [1, 3, 4, 5], values = [1, 4, 5, 7], capacity = 7
 * Sample Output:
 *   9  (items with weight 3 & 4 -> value 4 + 5 = 9)
 */
public class ZeroOneKnapsack {
    public static int maxValue(int[] weights, int[] values, int capacity) {
        int[] dp = new int[capacity + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int w = capacity; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[capacity];
    }

    public static void main(String[] args) {
        int[] weights = {1, 3, 4, 5};
        int[] values = {1, 4, 5, 7};
        int ans = maxValue(weights, values, 7);
        assert ans == 9;
        System.out.println("ZeroOneKnapsack(W=7) -> " + ans);
    }
}
