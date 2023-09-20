import java.util.Scanner;

public class MyCasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int int1 = input.nextInt();

        System.out.print("Enter another integer: ");
        int int2 = input.nextInt();

        System.out.println((double) int1 / int2);
        input.close();
    }
}
