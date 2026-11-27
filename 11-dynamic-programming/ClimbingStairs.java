/**
 * Problem: Climbing Stairs (1D Dynamic Programming)
 * You are climbing a staircase taking n steps to reach the top. Each time you can climb
 * either 1 or 2 steps. Return the number of distinct ways to reach the top.
 *
 * Explanation:
 * Let dp[i] be the number of ways to reach step i. Since you can arrive from step i-1
 * or step i-2, dp[i] = dp[i-1] + dp[i-2]. Because each state depends only on the previous
 * two states, optimize space from O(n) to O(1) using two rolling variables.
 *
 * Time Complexity: O(n) — single loop from 3 to n.
 * Space Complexity: O(1) — rolling state variables.
 *
 * Sample Input:
 *   n = 5
 * Sample Output:
 *   8
 */
public class ClimbingStairs {
    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int prev2 = 1;
        int prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    public static void main(String[] args) {
        int ans = climbStairs(5);
        assert ans == 8;
        assert climbStairs(1) == 1;
        assert climbStairs(2) == 2;
        System.out.println("ClimbingStairs(5) -> " + ans);
    }
}
