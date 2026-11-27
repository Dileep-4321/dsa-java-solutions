import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Problem: Top K Frequent Elements
 * Difficulty: Medium
 * Given an integer array nums and an integer k, return the k most frequent elements.
 *
 * Approach: Frequency Map + Size-K Min-Heap
 * Explanation:
 * Count frequencies with a HashMap, then maintain a min-heap ordered by frequency of size k.
 * Evicting the lowest-frequency element whenever size > k leaves the top k frequent entries.
 *
 * Time Complexity: O(n log k) where n is array length.
 * Space Complexity: O(n) for the frequency map and heap.
 * Edge Cases: All elements identical, k equals number of distinct elements.
 *
 * Sample Input:
 *   nums = [1, 1, 1, 2, 2, 3], k = 2
 * Sample Output:
 *   [1, 2]
 */
public class TopKFrequentElements {
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll().getKey();
        }
        return result;
    }

    public static void main(String[] args) {
        int[] res = topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2);
        assert Arrays.equals(res, new int[]{1, 2});
        System.out.println("TopKFrequentElements -> " + Arrays.toString(res));
    }
}
