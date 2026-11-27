/**
 * Problem: Valid Anagram
 * Given two lowercase English strings s and t, return true if t is an anagram of s,
 * and false otherwise.
 *
 * Explanation:
 * If lengths differ, they cannot be anagrams. Otherwise, use a fixed 26-element
 * frequency array: increment counts for characters in s and decrement for characters
 * in t. If all 26 counts return to zero, the strings are anagrams.
 *
 * Time Complexity: O(n) — linear in string length.
 * Space Complexity: O(1) — fixed array of size 26.
 *
 * Sample Input:
 *   s = "anagram", t = "nagaram"
 * Sample Output:
 *   true
 */
public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        boolean res1 = isAnagram("anagram", "nagaram");
        boolean res2 = isAnagram("rat", "car");
        assert res1;
        assert !res2;
        System.out.println("ValidAnagram(\"anagram\", \"nagaram\") -> " + res1);
    }
}
