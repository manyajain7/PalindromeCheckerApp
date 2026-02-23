public class UseCase9PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "racecar";

        System.out.println("Recursive Palindrome Checker");
        System.out.println("Word: " + word);

        if (isPalindrome(word, 0, word.length() - 1)) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }
    }

    public static boolean isPalindrome(String str, int start, int end) {

        // Base condition
        if (start >= end)
            return true;

        // Compare characters
        if (str.charAt(start) != str.charAt(end))
            return false;

        // Recursive call
        return isPalindrome(str, start + 1, end - 1);
    }
}