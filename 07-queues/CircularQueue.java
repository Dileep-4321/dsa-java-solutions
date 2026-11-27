/**
 * Problem: Design Circular Queue
 * Implement a fixed-capacity FIFO circular queue supporting enqueue, dequeue, front,
 * rear, isEmpty, and isFull in O(1) time.
 *
 * Explanation:
 * Back the queue with a fixed array and track head index and current size.
 * Compute the tail slot using modular arithmetic: (head + size) % capacity.
 * This reuses vacated leading slots without shifting elements.
 *
 * Time Complexity: O(1) for all operations.
 * Space Complexity: O(k) where k is the queue capacity.
 *
 * Sample Input:
 *   capacity=3: enqueue(10), enqueue(20), enqueue(30), dequeue(), enqueue(40)
 * Sample Output:
 *   front=20, rear=40, isFull=true
 */
public class CircularQueue {
    private final int[] data;
    private int head;
    private int size;

    public CircularQueue(int capacity) {
        this.data = new int[capacity];
        this.head = 0;
        this.size = 0;
    }

    public boolean enqueue(int value) {
        if (isFull()) {
            return false;
        }
        int tail = (head + size) % data.length;
        data[tail] = value;
        size++;
        return true;
    }

    public boolean dequeue() {
        if (isEmpty()) {
            return false;
        }
        head = (head + 1) % data.length;
        size--;
        return true;
    }

    public int front() {
        return isEmpty() ? -1 : data[head];
    }

    public int rear() {
        if (isEmpty()) {
            return -1;
        }
        int lastIdx = (head + size - 1) % data.length;
        return data[lastIdx];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == data.length;
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(3);
        assert q.enqueue(10);
        assert q.enqueue(20);
        assert q.enqueue(30);
        assert !q.enqueue(40);
        assert q.dequeue();
        assert q.enqueue(40);
        assert q.front() == 20;
        assert q.rear() == 40;
        assert q.isFull();
        System.out.println("CircularQueue -> front=" + q.front() + ", rear=" + q.rear() + ", isFull=" + q.isFull());
    }
}
