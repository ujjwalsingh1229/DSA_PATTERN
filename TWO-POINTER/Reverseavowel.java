public class Reverseavowel {

    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            if (!isVowel(arr[left])) {
                left++;
            }
            else if (!isVowel(arr[right])) {
                right--;
            }
            else {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }

    private boolean isVowel(char c) {

        c = Character.toLowerCase(c);

        return c == 'a' ||
               c == 'e' ||
               c == 'i' ||
               c == 'o' ||
               c == 'u';
    }

    public static void main(String[] args) {

        Reverseavowel obj = new Reverseavowel();

        System.out.println(obj.reverseVowels("hello"));
        System.out.println(obj.reverseVowels("leetcode"));
        System.out.println(obj.reverseVowels("IceCreAm"));
        System.out.println(obj.reverseVowels("Ujjwal"));
    }
}