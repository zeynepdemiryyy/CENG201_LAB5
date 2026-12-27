public class QueueUsingArrayDemo {
    public static void main(String[] args) {
        String[] students = {
            "Ali", "Ayse", "Mehmet", "Zeynep", "Can",
            "Deniz", "Ece", "Mert", "Elif", "Burak",
            "Selin", "Emre", "Derya", "Kerem", "Seda",
            "Arda", "Ipek", "Bora", "Ceren", "Onur"
        };

        Queue<String> queue = new Queue<>(10);
        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }

        System.out.println("Original queue: " + queue);
        System.out.println("Queue size: " + queue.size());
        System.out.println("First student: " + queue.peek());

        for (int i = 0; i < 3; i++) {
            System.out.println("Dequeued: " + queue.dequeue());
        }

        System.out.println("Remaining queue: " + queue);
        System.out.println("Remaining size: " + queue.size());

        /*
         * Linear-array limitation:
         * After inserting 10 items, rear is at index 9. Dequeuing three items
         * advances front but does not move rear backward. Since rear is still
         * at the last array index, enqueue(students[11]) reports a full queue
         * even though three cells at the beginning are unused.
         *
         * A circular queue solves this by wrapping rear to index 0 with
         * (rear + 1) % capacity and reusing freed cells.
         */
    }
}
