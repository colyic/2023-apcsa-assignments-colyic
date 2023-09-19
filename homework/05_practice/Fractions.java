public class Fractions {
    public static void main(String[] args) {
        int num1 = 1;
        int den1 = 2;
        int num2 = 2;
        int den2 = 5;

        if (den1 == den2) {
            int num = num1 + num2;
            System.out.println("The sum of " + num1 + "/" + den1 + " + " + num2 + "/" + den2 + " = " + num + "/" + den1);
        } else {
            int den = den1 * den2;
            int num = (num1 * den2) + (num2 * den1);
            System.out.println("The sum of " + num1 + "/" + den1 + " + " + num2 + "/" + den2 + " = " + num + "/" + den);
        }
    }
}