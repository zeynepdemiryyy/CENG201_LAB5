public class Bank {
    private final String[] tellers = new String[3];
    private final Queue waitingQueue = new Queue();

    public void arrive(String customerName) {
        System.out.println(customerName + " arrives.");
        int available = findAvailableTeller();
        if (available != -1) {
            tellers[available] = customerName;
            System.out.println(customerName + " is assigned to teller " + (available + 1) + ".");
        } else {
            waitingQueue.enqueue(customerName);
            System.out.println(customerName + " joins the waiting queue.");
        }
    }

    public void completeTransaction(int tellerNumber) {
        validateTellerNumber(tellerNumber);
        int index = tellerNumber - 1;
        if (tellers[index] == null) {
            System.out.println("Teller " + tellerNumber + " is already available.");
            return;
        }

        String completed = tellers[index];
        System.out.println(completed + " completes the transaction at teller " + tellerNumber + ".");
        tellers[index] = null;
        assignNextCustomer(index);
    }

    public void assignNextCustomer(int tellerIndex) {
        if (tellers[tellerIndex] == null && !waitingQueue.isEmpty()) {
            String nextCustomer = waitingQueue.dequeue();
            tellers[tellerIndex] = nextCustomer;
            System.out.println(nextCustomer + " is assigned to teller " + (tellerIndex + 1) + ".");
        }
    }

    public void displayStatus() {
        System.out.println("----- Bank Status -----");
        for (int i = 0; i < tellers.length; i++) {
            System.out.println("Teller " + (i + 1) + ": "
                    + (tellers[i] == null ? "Available" : tellers[i]));
        }
        System.out.print("Waiting queue: ");
        waitingQueue.display();
        System.out.println();
        System.out.println("Waiting count: " + waitingQueue.size());
    }

    private int findAvailableTeller() {
        for (int i = 0; i < tellers.length; i++) {
            if (tellers[i] == null) return i;
        }
        return -1;
    }

    private void validateTellerNumber(int tellerNumber) {
        if (tellerNumber < 1 || tellerNumber > tellers.length) {
            throw new IllegalArgumentException("Teller number must be between 1 and 3.");
        }
    }
}
