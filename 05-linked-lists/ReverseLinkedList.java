import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Reverse Linked List
 * Given the head of a singly linked list, reverse the list in-place and return the new head.
 *
 * Explanation:
 * Iterate through the list maintaining three pointers: prev, current, and nextNode.
 * At each step, save current.next, redirect current.next to prev, and advance both pointers.
 *
 * Time Complexity: O(n) — visits each node once.
 * Space Complexity: O(1) — constant pointer variables.
 *
 * Sample Input:
 *   1 -> 2 -> 3 -> 4 -> 5
 * Sample Output:
 *   [5, 4, 3, 2, 1]
 */
public class ReverseLinkedList {
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    public static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }
        return prev;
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
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        List<Integer> reversed = toList(reverse(head));
        assert reversed.equals(List.of(5, 4, 3, 2, 1));
        System.out.println("ReverseLinkedList -> " + reversed);
    }
}
