/**
 * Problem: Minimum Window Substring
 * Difficulty: Hard
 * Given strings s and t, return the shortest substring of s containing every character
 * of t (including duplicates). Return "" if no such window exists.
 *
 * Approach: Variable Sliding Window with Character Deficit Counter
 * Explanation:
 * Track needed character frequencies in an ASCII array[128] and a `missing` count equal
 * to t.length(). Expand right; decrement missing whenever we satisfy a needed character.
 * Once missing == 0, shrink left while maintaining validity and record the shortest window.
 *
 * Time Complexity: O(|s| + |t|).
 * Space Complexity: O(1) — fixed 128-element ASCII frequency table.
 * Edge Cases: t longer than s (""), identical strings, repeated chars in t.
 *
 * Sample Input:
 *   s = "ADOBECODEBANC", t = "ABC"
 * Sample Output:
 *   "BANC"
 */
public class MinimumWindowSubstring {
    public static String minWindow(String s, String t) {
        if (s == null || t == null || t.isEmpty() || s.length() < t.length()) {
            return "";
        }
        int[] need = new int[128];
        for (int i = 0; i < t.length(); i++) {
            need[t.charAt(i)]++;
        }
        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLen = Integer.MAX_VALUE;

        for (int right = 0; right < s.length(); right++) {
            char rc = s.charAt(right);
            if (need[rc] > 0) {
                missing--;
            }
            need[rc]--;

            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                char lc = s.charAt(left++);
                need[lc]++;
                if (need[lc] > 0) {
                    missing++;
                }
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        String ans = minWindow("ADOBECODEBANC", "ABC");
        assert ans.equals("BANC");
        assert minWindow("a", "aa").isEmpty();
        assert minWindow("a", "a").equals("a");
        System.out.println("MinimumWindowSubstring -> \"" + ans + "\"");
    }
}
