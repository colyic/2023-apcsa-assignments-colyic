public class Even {
    public static void main(String[] args) {
        System.out.println(isEven(13));
        System.out.println(isEven(18));
        System.out.println(isEven(6));
    }   
    
    public static boolean isEven(int n) {
        if (n == 1) {
            return false;
        } else if (n == 0) {
            return true;
        } else {
            return isEven(n - 2);
        }
    }
}
