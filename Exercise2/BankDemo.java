public class BankDemo {
    public static void main(String[] args) {
        Bank bank = new Bank();

        bank.arrive("Ali");
        bank.arrive("Ayse");
        bank.arrive("Mehmet");
        bank.arrive("Zeynep");
        bank.arrive("Can");
        bank.displayStatus();

        System.out.println();
        bank.completeTransaction(2);
        bank.displayStatus();

        System.out.println();
        bank.completeTransaction(1);
        bank.displayStatus();
    }
}
