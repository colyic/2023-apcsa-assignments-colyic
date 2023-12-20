package classwork.console_game;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // intro
        System.out.println("The year is 3000. Five years ago, a meteor struck Earth, wiping out all species except for humans, robots, and a mutated strain of pigeons.\n");
        
        // player one
        System.out.println("Choose Player One Species: ");
        System.out.println("1. Human \n2. Robot\n3. Pigeon");

        int playerOneChoice = input.nextInt();
        input.nextLine();

        System.out.print("Enter Player One Name: ");
        String playerOneName = input.nextLine();

        Adventurer playerOne = makeCharacter(playerOneChoice, playerOneName);

        // player two
        System.out.println("Choose Player Two Species: ");
        System.out.println("1. Human \n2. Robot\n3. Pigeon");

        int playerTwoChoice = input.nextInt();
        input.nextLine();

        System.out.print("Enter Player Two Name: ");
        String playerTwoName = input.nextLine();

        Adventurer playerTwo = makeCharacter(playerTwoChoice, playerTwoName);
    }

    public static Adventurer makeCharacter(int choice, String name) {
        if (choice == 1) {
            return new Human(name);
        } else if (choice == 2) {
            return new Robot(name);
        } else if (choice == 3) {
            return new Pigeon(name);
        } else {
            return null;
        }
    }

    public static String display() {
        return "";
    }
}
