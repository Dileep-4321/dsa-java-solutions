import java.util.Arrays;

/**
 * Problem: Product of Array Except Self
 * Difficulty: Medium
 * Given an integer array nums, return an array answer such that answer[i] equals the
 * product of all elements of nums except nums[i], without using division, in O(n) time.
 *
 * Approach: Prefix and Suffix Products in Output Array
 * Explanation:
 * First pass fills answer[i] with the product of all elements strictly to the left of i.
 * Second pass scans right to left maintaining a running suffix product and multiplying it
 * directly into answer[i].
 *
 * Time Complexity: O(n) — two linear passes.
 * Space Complexity: O(1) extra space (excluding the returned output array).
 * Edge Cases: Array containing one zero, array containing two zeros, negative values.
 *
 * Sample Input:
 *   nums = [1, 2, 3, 4]
 * Sample Output:
 *   [24, 12, 8, 6]
 */
public class ProductOfArrayExceptSelf {
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            ans[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            ans[i] *= suffix;
            suffix *= nums[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] res = productExceptSelf(new int[]{1, 2, 3, 4});
        assert Arrays.equals(res, new int[]{24, 12, 8, 6});
        assert Arrays.equals(productExceptSelf(new int[]{-1, 1, 0, -3, 3}), new int[]{0, 0, 9, 0, 0});
        System.out.println("ProductOfArrayExceptSelf -> " + Arrays.toString(res));
    }
}
