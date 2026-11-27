import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Problem: Two Sum
 * Given an integer array nums and an integer target, return the indices of the
 * two numbers such that they add up to target. Assume exactly one valid solution
 * exists and you may not use the same element twice.
 *
 * Explanation:
 * Traverse the array once while storing each seen value and its index in a HashMap.
 * For each element nums[i], compute complement = target - nums[i]. If complement is
 * already in the map, return the stored index and i immediately.
 *
 * Time Complexity: O(n) — single pass with O(1) average HashMap lookup/insert.
 * Space Complexity: O(n) — HashMap stores up to n elements in the worst case.
 *
 * Sample Input:
 *   nums = [2, 7, 11, 15], target = 9
 * Sample Output:
 *   [0, 1]
 */
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No two sum solution found");
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int[] result = twoSum(nums, 9);
        assert Arrays.equals(result, new int[]{0, 1});
        assert Arrays.equals(twoSum(new int[]{3, 2, 4}, 6), new int[]{1, 2});
        System.out.println("TwoSum Input: nums=" + Arrays.toString(nums) + ", target=9 -> Output: " + Arrays.toString(result));
    }
}
