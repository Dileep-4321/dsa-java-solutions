import java.util.Arrays;

/**
 * Problem: Fractional Knapsack
 * Difficulty: Medium
 * Given items with weights and values and a knapsack capacity W, maximize total value
 * when fractions of an item may be taken.
 *
 * Approach: Greedy by Value-to-Weight Ratio
 * Explanation:
 * Sort items in descending order of (value / weight). Take whole items while capacity
 * permits; when the next item exceeds remaining capacity, take the exact remaining
 * fraction and stop.
 *
 * Time Complexity: O(n log n) — sorting items by unit value.
 * Space Complexity: O(n) — item array.
 * Edge Cases: Zero capacity (0.0), capacity exceeding total weight (sum of all values).
 *
 * Sample Input:
 *   values = [60, 100, 120], weights = [10, 20, 30], capacity = 50
 * Sample Output:
 *   240.0
 */
public class FractionalKnapsack {
    record Item(int value, int weight) {
        double ratio() { return (double) value / weight; }
    }

    public static double maxProfit(int[] values, int[] weights, int capacity) {
        if (capacity <= 0 || values.length == 0) {
            return 0.0;
        }
        int n = values.length;
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(values[i], weights[i]);
        }
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio(), a.ratio()));

        double total = 0.0;
        int remaining = capacity;
        for (Item item : items) {
            if (remaining == 0) break;
            if (item.weight() <= remaining) {
                total += item.value();
                remaining -= item.weight();
            } else {
                total += item.ratio() * remaining;
                remaining = 0;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        double ans = maxProfit(new int[]{60, 100, 120}, new int[]{10, 20, 30}, 50);
        assert Math.abs(ans - 240.0) < 1e-6;
        assert Math.abs(maxProfit(new int[]{60}, new int[]{10}, 0)) < 1e-6;
        System.out.println("FractionalKnapsack(50) -> " + ans);
    }
}
