public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "radar";
        char[] characters = word.toCharArray();

        int start = 0;
        int end = characters.length - 1;

        boolean isPalindrome = true;

        System.out.println("Character Array Based Palindrome Check");
        System.out.println("Word: " + word);

        while (start < end) {
            if (characters[start] != characters[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        if (isPalindrome) {
            System.out.println(word + " is a Palindrome.");
        } else {
            System.out.println(word + " is NOT a Palindrome.");
        }
    }
}