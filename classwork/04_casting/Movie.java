import java.util.Scanner;

public class Movie {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter movie rating (as a decimal): ");
        double rating = input.nextDouble();

        System.out.println("Rating rounded: " + (int) (rating + 0.5));

        input.close();
    }
}
