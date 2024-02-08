public class PermuteString {
    public static void main(String[] args) {
        permute("ABC", 0, "ABC".length());
    }

    public static void permute(String str, int l, int r) {
        if (str.length() == 0) {
            System.out.println(str);
        } else {
            for (int i = 0; i < r; i++) {
                permute(str.substring(1), l + 1, r - 1);
            }
        }
    }
}
