import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        // currency
        Currency dollar = new Currency(12.45);
        System.out.println("Value of bankroll: " + dollar.toString());
        System.out.println("Dollars: " + dollar.getDollars());
        System.out.println("Cents: " + dollar.getCents());

        Currency dollar2 = new Currency(20.56);
        System.out.println("Value of bankroll: " + dollar2.toString());
        System.out.println("Dollars: " + dollar2.getDollars());
        System.out.println("Cents: " + dollar2.getCents());

        Currency dollar3 = new Currency(67.78);
        System.out.println("Value of bankroll: " + dollar3.toString());
        System.out.println("Dollars: " + dollar3.getDollars());
        System.out.println("Cents: " + dollar3.getCents());

        // extremes
        Scanner input = new Scanner(System.in);

        // max
        System.out.println("Guess the maximum Integer value: ");

        Integer max = input.nextInt();
        System.out.println(max);

        Extremes extreme = new Extremes();

        System.out.println("You were off by " + extreme.maxDiff(max));
        
        // min
        System.out.println("Guess the minimum Integer value: ");

        Integer min = input.nextInt();
        System.out.println(min);

        System.out.println("You were off by " + extreme.maxDiff(min));

        input.close();
    }
}
