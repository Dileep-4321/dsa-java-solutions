/**
 * Problem: Power of Two & Brian Kernighan's Set-Bit Counter
 * Difficulty: Easy
 * 1) Determine whether an integer n is an exact power of two in O(1) time.
 * 2) Count the number of 1-bits in an integer using Brian Kernighan's bit-clearing trick.
 *
 * Approach: Lowest Set Bit Clearing (n & (n - 1))
 * Explanation:
 * Subtracting 1 flips the lowest set bit to 0 and all trailing zeros to 1, so n & (n - 1)
 * clears the lowest set bit. A positive integer is a power of two iff it has exactly one
 * set bit, meaning (n > 0) && ((n & (n - 1)) == 0).
 *
 * Time Complexity: O(1) for isPowerOfTwo; O(k) where k <= 32 is the count of set bits.
 * Space Complexity: O(1).
 * Edge Cases: n = 0 (false), negative numbers (false), Integer.MIN_VALUE (false).
 *
 * Sample Input:
 *   isPowerOfTwo(16) -> true; countSetBits(29 [11101]) -> 4
 * Sample Output:
 *   true, 4
 */
public class PowerOfTwoAndSetBits {
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        assert isPowerOfTwo(1);
        assert isPowerOfTwo(16);
        assert !isPowerOfTwo(0);
        assert !isPowerOfTwo(-8);
        assert !isPowerOfTwo(Integer.MIN_VALUE);
        assert countSetBits(29) == 4;
        assert countSetBits(0) == 0;
        System.out.println("PowerOfTwoAndSetBits -> verified");
    }
}
