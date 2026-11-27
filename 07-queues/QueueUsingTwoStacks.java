import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Problem: Implement Queue Using Two Stacks
 * Implement a FIFO queue supporting push, pop, peek, and empty using only two LIFO stacks.
 *
 * Explanation:
 * Push incoming values onto inbox. When popping or peeking, if outbox is empty, transfer
 * all elements from inbox to outbox (reversing their order into FIFO). Each element moves
 * from inbox to outbox at most once, giving amortized O(1) time per operation.
 *
 * Time Complexity: Amortized O(1) per operation (worst-case O(n) during a transfer).
 * Space Complexity: O(n) to store n queued elements.
 *
 * Sample Input:
 *   push(1), push(2), peek(), pop(), push(3), pop(), pop()
 * Sample Output:
 *   peek=1, popped=[1, 2, 3]
 */
public class QueueUsingTwoStacks {
    private final Deque<Integer> inbox = new ArrayDeque<>();
    private final Deque<Integer> outbox = new ArrayDeque<>();

    public void push(int x) {
        inbox.push(x);
    }

    public int pop() {
        shiftIfNeeded();
        return outbox.pop();
    }

    public int peek() {
        shiftIfNeeded();
        return outbox.peek();
    }

    public boolean empty() {
        return inbox.isEmpty() && outbox.isEmpty();
    }

    private void shiftIfNeeded() {
        if (outbox.isEmpty()) {
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop());
            }
        }
    }

    public static void main(String[] args) {
        QueueUsingTwoStacks q = new QueueUsingTwoStacks();
        q.push(1);
        q.push(2);
        assert q.peek() == 1;
        assert q.pop() == 1;
        q.push(3);
        assert q.pop() == 2;
        assert q.pop() == 3;
        assert q.empty();
        System.out.println("QueueUsingTwoStacks -> FIFO order [1, 2, 3] verified");
    }
}
