import java.util.*;

public class UseCase13PalindromeCheckerApp {

    // Method 1: Using StringBuilder reverse
    public static boolean reverseMethod(String input) {
        String processed = input.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(processed).reverse().toString();
        return processed.equals(reversed);
    }

    // Method 2: Using Stack
    public static boolean stackMethod(String input) {

        String processed = input.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();

        for (char c : processed.toCharArray())
            stack.push(c);

        for (char c : processed.toCharArray())
            if (c != stack.pop())
                return false;

        return true;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Palindrome Checker App (UC13 - Performance Comparison) ===");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        long start1 = System.nanoTime();
        boolean result1 = reverseMethod(input);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        boolean result2 = stackMethod(input);
        long end2 = System.nanoTime();

        System.out.println("\nResults:");
        System.out.println("Reverse Method: " + result1);
        System.out.println("Time Taken: " + (end1 - start1) + " ns");

        System.out.println("\nStack Method: " + result2);
        System.out.println("Time Taken: " + (end2 - start2) + " ns");

        scanner.close();
    }
}
