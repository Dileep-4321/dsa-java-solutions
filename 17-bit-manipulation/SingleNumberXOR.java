/**
 * Problem: Single Number (Bitwise XOR)
 * Difficulty: Easy
 * Given a non-empty integer array where every element appears exactly twice except one,
 * find and return that single unique element in O(n) time and O(1) space.
 *
 * Approach: XOR Cancellation
 * Explanation:
 * Because x ^ x = 0 and x ^ 0 = x (and XOR is commutative and associative), XORing every
 * element cancels all paired numbers and leaves only the unique value.
 *
 * Time Complexity: O(n).
 * Space Complexity: O(1).
 * Edge Cases: Single-element array, negative integers, zero as the unique element.
 *
 * Sample Input:
 *   nums = [4, 1, 2, 1, 2]
 * Sample Output:
 *   4
 */
public class SingleNumberXOR {
    public static int singleNumber(int[] nums) {
        int acc = 0;
        for (int num : nums) {
            acc ^= num;
        }
        return acc;
    }

    public static void main(String[] args) {
        assert singleNumber(new int[]{4, 1, 2, 1, 2}) == 4;
        assert singleNumber(new int[]{-3, 7, -3}) == 7;
        assert singleNumber(new int[]{0}) == 0;
        System.out.println("SingleNumberXOR -> verified");
    }
}
