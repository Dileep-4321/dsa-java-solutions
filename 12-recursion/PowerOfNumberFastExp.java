/**
 * Problem: Fast Exponentiation (Pow(x, n))
 * Compute x raised to the integer power n (x^n) efficiently using recursion.
 *
 * Explanation:
 * Apply exponentiation by squaring: if n is negative, convert to (1/x)^(-n) using long
 * to safely handle Integer.MIN_VALUE. Recursively compute half = pow(x, n / 2); return
 * half * half when n is even, or half * half * x when n is odd.
 *
 * Time Complexity: O(log |n|) — exponent halves at every recursive step.
 * Space Complexity: O(log |n|) — recursion call stack depth.
 *
 * Sample Input:
 *   x = 2.0, n = 10; x = 2.0, n = -2
 * Sample Output:
 *   1024.0, 0.25
 */
public class PowerOfNumberFastExp {
    public static double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        return fastPow(x, exp);
    }

    private static double fastPow(double x, long exp) {
        if (exp == 0) {
            return 1.0;
        }
        double half = fastPow(x, exp / 2);
        return (exp % 2 == 0) ? half * half : half * half * x;
    }

    public static void main(String[] args) {
        double p1 = myPow(2.0, 10);
        double p2 = myPow(2.0, -2);
        assert Math.abs(p1 - 1024.0) < 1e-9;
        assert Math.abs(p2 - 0.25) < 1e-9;
        System.out.println("myPow(2.0, 10)=" + p1 + ", myPow(2.0, -2)=" + p2);
    }
}
