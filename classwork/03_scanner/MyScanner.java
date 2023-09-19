import java.util.Scanner;

public class MyScanner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();

        input.nextLine();

        System.out.print("Enter your name: ");
        String name = input.nextLine();
        
        System.out.println("Hi " + name + "!");
        System.out.println("You look older than " + age + "!");

        input.close();
    }    
}
