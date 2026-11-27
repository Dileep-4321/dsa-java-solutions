import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Problem: Merge K Sorted Linked Lists
 * Difficulty: Hard
 * Given an array of k ascending sorted singly linked lists, merge all lists into one
 * sorted linked list and return its head.
 *
 * Approach: Min-Heap Multi-Way Merge
 * Explanation:
 * Push the head of every non-empty list into a min-heap ordered by node value. Repeatedly
 * extract the smallest node, append it to the merged list, and push its `.next` node if non-null.
 *
 * Time Complexity: O(N log k) where N is total nodes across all k lists.
 * Space Complexity: O(k) for the min-heap.
 * Edge Cases: Empty input array, all lists null, lists of unequal lengths.
 *
 * Sample Input:
 *   [[1, 4, 5], [1, 3, 4], [2, 6]]
 * Sample Output:
 *   [1, 1, 2, 3, 4, 4, 5, 6]
 */
public class MergeKSortedLists {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(n -> n.val));
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            tail.next = smallest;
            tail = tail.next;
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }
        }
        return dummy.next;
    }

    private static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : vals) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        while (head != null) {
            out.add(head.val);
            head = head.next;
        }
        return out;
    }

    public static void main(String[] args) {
        ListNode merged = mergeKLists(new ListNode[]{build(1, 4, 5), build(1, 3, 4), build(2, 6)});
        List<Integer> out = toList(merged);
        assert out.equals(List.of(1, 1, 2, 3, 4, 4, 5, 6));
        assert mergeKLists(new ListNode[]{}) == null;
        System.out.println("MergeKSortedLists -> " + out);
    }
}
