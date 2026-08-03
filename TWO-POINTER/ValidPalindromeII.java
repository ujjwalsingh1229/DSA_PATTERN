public class ValidPalindromeII {

    public static boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return isPalindrome(s, left + 1, right) ||
                       isPalindrome(s, left, right - 1);
            }
        }

        return true;
    }

    private static boolean isPalindrome(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String s1 = "aba";
        String s2 = "abda";
        String s3 = "abe";

        System.out.println("Input: " + s1 + " -> " + validPalindrome(s1));
        System.out.println("Input: " + s2 + " -> " + validPalindrome(s2));
        System.out.println("Input: " + s3 + " -> " + validPalindrome(s3));
    }
}