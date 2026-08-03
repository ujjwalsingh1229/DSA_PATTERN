public class Reverseastring {

    public void reverseString(char[] s) {

        int left = 0;
        int right = s.length - 1;

        while (left < right) {

            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {

        Reverseastring rs = new Reverseastring();

        char[] s = {'u','j','j','w','a','l'};

        rs.reverseString(s);

        System.out.println(new String(s));
    }
}