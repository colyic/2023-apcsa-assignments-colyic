package ReverseString;

public class ReverseString {
    public static String reverse(String s) {
        if (s.length() == 1) {
            return s;
        } else {
            return s.charAt(s.length() - 1) + reverse(s.substring(0, s.length() - 1));
        }
    }

    public static String reverse(String s, int index) {
        if (s.length() == 1) {
            return s;
        } else {
            return s.charAt(s.length() - 1) + reverse(s.substring(0, s.length() - (index + 1)));
        }
    }

    public static void main(String[] args) {
        System.out.println(reverse("hello"));
        System.out.println(reverse("hello", 0));
    }
}
