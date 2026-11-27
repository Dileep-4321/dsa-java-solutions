import java.util.Arrays;

/**
 * Problem: Counting Bits
 * Difficulty: Easy
 * Given an integer n >= 0, return an array ans of length n + 1 where ans[i] is the number
 * of 1-bits (Hamming weight) in the binary representation of i.
 *
 * Approach: Bit-Shift DP (Least Significant Bit Recurrence)
 * Explanation:
 * Shifting i right by 1 (i >> 1) drops the lowest bit; therefore:
 *   bits[i] = bits[i >> 1] + (i & 1).
 *
 * Time Complexity: O(n) — O(1) per integer.
 * Space Complexity: O(n) for the output array.
 * Edge Cases: n = 0 ([0]), powers of two (exactly 1 set bit).
 *
 * Sample Input:
 *   n = 5
 * Sample Output:
 *   [0, 1, 1, 2, 1, 2]
 */
public class CountingBits {
    public static int[] countBits(int n) {
        int[] bits = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            bits[i] = bits[i >> 1] + (i & 1);
        }
        return bits;
    }

    public static void main(String[] args) {
        int[] res = countBits(5);
        assert Arrays.equals(res, new int[]{0, 1, 1, 2, 1, 2});
        assert Arrays.equals(countBits(0), new int[]{0});
        System.out.println("CountingBits(5) -> " + Arrays.toString(res));
    }
}
