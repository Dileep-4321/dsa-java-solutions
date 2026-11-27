import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Longest Substring Without Repeating Characters
 * Given a string s, find the length of the longest substring without duplicate characters.
 *
 * Explanation:
 * Use a sliding window [left, right] paired with a HashMap recording the last seen
 * index of each character. Whenever a character repeats inside the current window,
 * advance left to lastSeen + 1 and update the maximum window length.
 *
 * Time Complexity: O(n) — each pointer moves forward at most n times.
 * Space Complexity: O(min(n, k)) — k is the character set size stored in the map.
 *
 * Sample Input:
 *   s = "abcabcbb"
 * Sample Output:
 *   3  ("abc")
 */
public class LongestSubstringWithoutRepeating {
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;
        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastSeen.containsKey(ch) && lastSeen.get(ch) >= left) {
                left = lastSeen.get(ch) + 1;
            }
            lastSeen.put(ch, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        int ans = lengthOfLongestSubstring("abcabcbb");
        assert ans == 3;
        assert lengthOfLongestSubstring("bbbbb") == 1;
        assert lengthOfLongestSubstring("pwwkew") == 3;
        System.out.println("LongestSubstring(\"abcabcbb\") -> " + ans);
    }
}
