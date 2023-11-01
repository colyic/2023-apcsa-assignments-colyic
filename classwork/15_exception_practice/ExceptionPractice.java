public class ExceptionPractice {
    public static boolean isEven(int n) throws Exception {
        if (n % 2 != 0) {
            throw new Exception("Cannot be odd");
        } else {
            return true;
        }
    }

    public static boolean isPositive(int[] arr) throws Exception {
        for (int i : arr) {
            if (i < 0) {
                throw new Exception("Cannot be negative");
            }
        }
        return true;
    }

    // because try and catch are separated
    // 3
}
