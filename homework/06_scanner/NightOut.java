import java.util.Scanner;

public class NightOut {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How much does dinner usually cost?");
        double dinner = input.nextDouble();

        System.out.print("How much is laser tag for one person?");
        double laserTag = input.nextDouble();

        System.out.print("How much does dinner usually cost?");
        double iceCream = input.nextDouble();

        dinner = dinner + (dinner * 2);
        laserTag *= 2;
        iceCream = iceCream + (iceCream * 1/3);

        double total = dinner + laserTag + iceCream;

        System.out.println("Dinner: " + dinner);
        System.out.println("Laser Tag: " + laserTag);
        System.out.println("Ice Cream: " + iceCream);
        System.out.println("Grand Total: " + total);

        input.close();
    }
}
