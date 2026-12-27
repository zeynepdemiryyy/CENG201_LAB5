import java.util.NoSuchElementException;

public class Stack {
    private final char[] items;
    private int top = -1;

    public Stack(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Capacity cannot be negative.");
        items = new char[capacity];
    }

    public void push(char value) {
        if (top == items.length - 1) {
            throw new IllegalStateException("Stack is full.");
        }
        items[++top] = value;
    }

    public char pop() {
        if (isEmpty()) throw new NoSuchElementException("Stack is empty.");
        return items[top--];
    }

    public boolean isEmpty() {
        return top == -1;
    }
}
