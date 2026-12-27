import java.util.NoSuchElementException;

/**
 * Generic linear array-based queue (FIFO).
 * Note: This implementation does not reuse array cells freed at the front.
 */
public class Queue<T> {
    private final T[] items;
    private int front = 0;
    private int rear = -1;
    private int count = 0;

    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive.");
        }
        items = (T[]) new Object[capacity];
    }

    public void enqueue(T item) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full.");
        }
        items[++rear] = item;
        count++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }
        T removed = items[front];
        items[front] = null;
        front++;
        count--;
        return removed;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }
        return items[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return rear == items.length - 1;
    }

    public int size() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < count; i++) {
            if (i > 0) result.append(", ");
            result.append(items[front + i]);
        }
        return result.append(']').toString();
    }
}
