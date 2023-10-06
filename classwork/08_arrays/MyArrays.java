public class MyArrays {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        System.out.println(ArrayToString(array));
    }

    public static String ArrayToString(int[] arr) {
        String arrStr = "";
        for (int i = 0; i < arr.length; i++) {
            arrStr += arr[i];

            if (i != arr.length - 1) {
                arrStr += ", ";
            }
        }
        return "[" + arrStr + "]";
    }
}
