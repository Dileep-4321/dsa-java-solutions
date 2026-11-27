/**
 * Problem: Longest Common Subsequence (LCS)
 * Difficulty: Medium
 * Given two strings text1 and text2, return the length of their longest common subsequence
 * (characters preserving relative order without needing to be contiguous).
 *
 * Approach: Bottom-Up 2D Dynamic Programming (Space-Optimized Rolling Row)
 * Explanation:
 * If text1[i-1] == text2[j-1], dp[i][j] = 1 + dp[i-1][j-1]; otherwise
 * dp[i][j] = max(dp[i-1][j], dp[i][j-1]). Using two rolling 1D rows reduces space to O(min(m, n)).
 *
 * Time Complexity: O(m * n).
 * Space Complexity: O(n) using rolling 1D arrays.
 * Edge Cases: No common characters (0), identical strings (length), empty string (0).
 *
 * Sample Input:
 *   text1 = "abcde", text2 = "ace"
 * Sample Output:
 *   3  ("ace")
 */
public class LongestCommonSubsequence {
    public static int lcs(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[] prev = new int[n + 1];
        for (int i = 1; i <= m; i++) {
            int[] curr = new int[n + 1];
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    curr[j] = 1 + prev[j - 1];
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            prev = curr;
        }
        return prev[n];
    }

    public static void main(String[] args) {
        int ans = lcs("abcde", "ace");
        assert ans == 3;
        assert lcs("abc", "def") == 0;
        assert lcs("abc", "abc") == 3;
        System.out.println("LongestCommonSubsequence(\"abcde\", \"ace\") -> " + ans);
    }
}
