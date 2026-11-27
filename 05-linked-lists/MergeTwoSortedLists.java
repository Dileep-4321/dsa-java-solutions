import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Merge Two Sorted Linked Lists
 * Difficulty: Easy
 * Given the heads of two ascending sorted singly linked lists, merge them into one sorted
 * linked list by splicing together the existing nodes.
 *
 * Approach: Iterative Dummy-Head Merge
 * Explanation:
 * Attach a sentinel dummy head and advance a tail pointer, always linking whichever list
 * currently has the smaller head value. Attach any remaining tail directly at the end.
 *
 * Time Complexity: O(m + n).
 * Space Complexity: O(1) — reuses existing list nodes.
 * Edge Cases: Either or both lists null, duplicate values across lists.
 *
 * Sample Input:
 *   l1 = [1, 2, 4], l2 = [1, 3, 4]
 * Sample Output:
 *   [1, 1, 2, 3, 4, 4]
 */
public class MergeTwoSortedLists {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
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
        List<Integer> out = toList(merge(build(1, 2, 4), build(1, 3, 4)));
        assert out.equals(List.of(1, 1, 2, 3, 4, 4));
        assert merge(null, null) == null;
        System.out.println("MergeTwoSortedLists -> " + out);
    }
}
