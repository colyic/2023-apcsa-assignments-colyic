public class Exceptions {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int c = a / b;
        } catch (Exception e) {
            System.out.println("Exception division by zero");
            e.printStackTrace();
        }
    }
}
