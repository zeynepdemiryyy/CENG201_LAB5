public class Queue {
    private Node front;
    private Node rear;
    private int size;

    public void enqueue(String customerName) {
        Node newNode = new Node(customerName);
        if (isEmpty()) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public String dequeue() {
        if (isEmpty()) {
            return null;
        }
        String customer = front.customerName;
        front = front.next;
        size--;
        if (front == null) {
            rear = null;
        }
        return customer;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.print("None");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.print(current.customerName);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
    }
}
