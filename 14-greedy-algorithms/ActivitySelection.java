import java.util.Arrays;
import java.util.Comparator;

/**
 * Problem: Activity Selection (Maximum Non-Overlapping Intervals)
 * Difficulty: Medium
 * Given start[] and end[] times for n activities, find the maximum number of mutually
 * compatible activities a single person can perform.
 *
 * Approach: Greedy (Earliest Finish Time First)
 * Explanation:
 * Sort activities in ascending order of end time. Always pick the next activity whose
 * start time is >= the finish time of the last chosen activity. Choosing the earliest
 * finishing activity leaves the maximum remaining timeline for subsequent activities.
 *
 * Time Complexity: O(n log n) — sorting dominates linear greedy pass.
 * Space Complexity: O(n) — storing paired intervals.
 * Edge Cases: Empty input (0), single activity (1), touching endpoints (start == prevEnd).
 *
 * Sample Input:
 *   start = [1, 3, 0, 5, 8, 5], end = [2, 4, 6, 7, 9, 9]
 * Sample Output:
 *   4
 */
public class ActivitySelection {
    public static int maxActivities(int[] start, int[] end) {
        if (start == null || start.length == 0) {
            return 0;
        }
        int n = start.length;
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            intervals[i][0] = start[i];
            intervals[i][1] = end[i];
        }
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));

        int count = 1;
        int lastEnd = intervals[0][1];
        for (int i = 1; i < n; i++) {
            if (intervals[i][0] >= lastEnd) {
                count++;
                lastEnd = intervals[i][1];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int ans = maxActivities(new int[]{1, 3, 0, 5, 8, 5}, new int[]{2, 4, 6, 7, 9, 9});
        assert ans == 4;
        assert maxActivities(new int[]{}, new int[]{}) == 0;
        assert maxActivities(new int[]{1}, new int[]{5}) == 1;
        System.out.println("ActivitySelection -> " + ans);
    }
}
