/**
 * Problem: Linked List Cycle Detection (Floyd's Tortoise and Hare)
 * Given the head of a singly linked list, determine whether the list contains a cycle.
 *
 * Explanation:
 * Advance a slow pointer by 1 step and a fast pointer by 2 steps per iteration.
 * If the list has a cycle, fast eventually laps slow and they meet at the same node.
 * If fast reaches null, the list is acyclic.
 *
 * Time Complexity: O(n) — linear traversal.
 * Space Complexity: O(1) — two pointers, no HashSet required.
 *
 * Sample Input:
 *   3 -> 2 -> 0 -> -4 (tail connects back to node 2)
 * Sample Output:
 *   true
 */
public class DetectCycleFloyd {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2; // cycle

        boolean cyclic = hasCycle(n1);
        assert cyclic;

        ListNode acyclicHead = new ListNode(1);
        acyclicHead.next = new ListNode(2);
        assert !hasCycle(acyclicHead);
        System.out.println("DetectCycleFloyd (cyclic list) -> " + cyclic);
    }
}
