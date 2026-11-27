import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Problem: Group Anagrams
 * Difficulty: Medium
 * Given an array of lowercase English strings, group all anagrams together.
 *
 * Approach: Frequency Signature Hashing
 * Explanation:
 * Build a canonical 26-count character signature key for each word and bucket strings
 * sharing the exact same key in a HashMap. This avoids O(k log k) per-word sorting.
 *
 * Time Complexity: O(n * k) where n is number of words and k is max word length.
 * Space Complexity: O(n * k) for grouped lists and keys.
 * Edge Cases: Empty strings [""], single word, all distinct words.
 *
 * Sample Input:
 *   ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Sample Output:
 *   3 groups: [["eat","tea","ate"], ["tan","nat"], ["bat"]]
 */
public class GroupAnagrams {
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> buckets = new HashMap<>();
        for (String s : strs) {
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
            }
            StringBuilder key = new StringBuilder(52);
            for (int c : count) {
                key.append('#').append(c);
            }
            buckets.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(buckets.values());
    }

    public static void main(String[] args) {
        List<List<String>> groups = groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});
        assert groups.size() == 3;
        assert groupAnagrams(new String[]{""}).size() == 1;
        System.out.println("GroupAnagrams -> " + groups);
    }
}
