import java.util.PriorityQueue;

/**
 * Problem: Kth Largest Element in an Array
 * Difficulty: Medium
 * Given an integer array nums and an integer k, return the kth largest element in sorted order.
 *
 * Approach: Fixed-Size Min-Heap (PriorityQueue)
 * Explanation:
 * Maintain a min-heap of size at most k. Push each element and poll the smallest whenever
 * heap size exceeds k. After processing all elements, the heap root holds the kth largest value.
 *
 * Time Complexity: O(n log k) — n heap operations bounded by size k.
 * Space Complexity: O(k) — min-heap storage.
 * Edge Cases: k = 1 (maximum), k = n (minimum), duplicate elements.
 *
 * Sample Input:
 *   nums = [3, 2, 1, 5, 6, 4], k = 2
 * Sample Output:
 *   5
 */
public class KthLargestElement {
    public static int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k + 1);
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int ans = findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2);
        assert ans == 5;
        assert findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4) == 4;
        System.out.println("KthLargestElement -> " + ans);
    }
}
