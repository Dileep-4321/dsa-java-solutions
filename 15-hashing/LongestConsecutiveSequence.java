import java.util.HashSet;
import java.util.Set;

/**
 * Problem: Longest Consecutive Sequence
 * Difficulty: Medium
 * Given an unsorted integer array nums, return the length of the longest consecutive
 * elements sequence in O(n) time.
 *
 * Approach: HashSet Sequence-Start Expansion
 * Explanation:
 * Insert all values into a HashSet. Iterate over unique values; only start counting upward
 * (num + 1, num + 2, ...) when (num - 1) is NOT in the set. Thus each value is visited at
 * most twice overall, guaranteeing linear time.
 *
 * Time Complexity: O(n) average.
 * Space Complexity: O(n) for the HashSet.
 * Edge Cases: Empty array (0), duplicate numbers, negative integers.
 *
 * Sample Input:
 *   nums = [100, 4, 200, 1, 3, 2]
 * Sample Output:
 *   4  ([1, 2, 3, 4])
 */
public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int best = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int curr = num;
                int length = 1;
                while (set.contains(curr + 1)) {
                    curr++;
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int ans = longestConsecutive(new int[]{100, 4, 200, 1, 3, 2});
        assert ans == 4;
        assert longestConsecutive(new int[]{}) == 0;
        assert longestConsecutive(new int[]{0, -1, 1, 2, 2}) == 4;
        System.out.println("LongestConsecutiveSequence -> " + ans);
    }
}
