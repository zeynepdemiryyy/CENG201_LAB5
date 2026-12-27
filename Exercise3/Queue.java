import java.util.NoSuchElementException;

public class Queue {
    private final char[] items;
    private int front = 0;
    private int rear = -1;
    private int count = 0;

    public Queue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive.");
        items = new char[capacity];
    }

    public void enqueue(char value) {
        if (isFull()) throw new IllegalStateException("Queue is full.");
        rear = (rear + 1) % items.length;
        items[rear] = value;
        count++;
    }

    public char dequeue() {
        if (isEmpty()) throw new NoSuchElementException("Queue is empty.");
        char value = items[front];
        front = (front + 1) % items.length;
        count--;
        return value;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private boolean isFull() {
        return count == items.length;
    }
}
