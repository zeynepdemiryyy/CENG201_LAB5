import java.util.Scanner;

public class PalindromeDemo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a word: ");
            String input = scanner.nextLine();

            Stack stack = new Stack(input.length());
            Queue queue = new Queue(Math.max(1, input.length()));

            for (int i = 0; i < input.length(); i++) {
                char character = input.charAt(i);
                stack.push(character);
                queue.enqueue(character);
            }

            boolean palindrome = true;
            while (!stack.isEmpty()) {
                if (stack.pop() != queue.dequeue()) {
                    palindrome = false;
                    break;
                }
            }

            System.out.println(input + (palindrome
                    ? " is a palindrome."
                    : " is not a palindrome."));
        }
    }
}
