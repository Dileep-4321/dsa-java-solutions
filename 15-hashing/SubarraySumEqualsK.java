import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Subarray Sum Equals K
 * Difficulty: Medium
 * Given an integer array nums (which may contain negative values) and an integer k,
 * return the total number of contiguous subarrays whose sum equals k.
 *
 * Approach: Prefix Sum + Frequency HashMap
 * Explanation:
 * Maintain running prefixSum and a map from prefixSum -> occurrence count (seeded with 0 -> 1).
 * For each element, any prior prefix equal to (prefixSum - k) forms a valid subarray ending
 * at the current index. Add prefixFreq.getOrDefault(prefixSum - k, 0) to the answer.
 *
 * Time Complexity: O(n) — single pass.
 * Space Complexity: O(n) — up to n distinct prefix sums stored.
 * Edge Cases: Negative numbers, zero values, k = 0.
 *
 * Sample Input:
 *   nums = [1, 2, 3], k = 3
 * Sample Output:
 *   2  ([1, 2] and [3])
 */
public class SubarraySumEqualsK {
    public static int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int sum = 0;
        int count = 0;
        for (int num : nums) {
            sum += num;
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.put(sum, prefixCount.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        assert subarraySum(new int[]{1, 2, 3}, 3) == 2;
        assert subarraySum(new int[]{1, -1, 0}, 0) == 3;
        System.out.println("SubarraySumEqualsK -> verified");
    }
}
