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

        int playerOneChar = input.nextInt();
        input.nextLine();

        System.out.print("Enter Player One Name: ");
        String playerOneName = input.nextLine();
        System.out.println();

        Adventurer playerOne = makeCharacter(playerOneChar, playerOneName);

        // player two
        System.out.println("Choose Player Two Species: ");
        System.out.println("1. Human \n2. Robot\n3. Pigeon");

        int playerTwoChar = input.nextInt();
        input.nextLine();

        System.out.print("Enter Player Two Name: ");
        String playerTwoName = input.nextLine();
        System.out.println();

        Adventurer playerTwo = makeCharacter(playerTwoChar, playerTwoName);

        while (true) {
            if (playerOne.getHP() <= 0) {
                System.out.println(playerTwo.getName() + " has won");
                System.out.println(playerTwo.getSpecies() + "s now rule the world");
                break;
            } else if (playerTwo.getHP() <= 0) {
                System.out.println(playerOne.getName() + " has won");
                System.out.println(playerOne.getSpecies() + "s now rule the world");
                break;
            }

            display(playerOne);
            display(playerTwo);

            System.out.println(playerOne.getName() + "'s turn: ");
            System.out.println("1. Attack \n2. Special Move\n3. Heal");

            int playerOneChoice = input.nextInt();
            input.nextLine();

            makeSelection(playerOne, playerTwo, playerOneChoice);
1
            display(playerOne);
            display(playerTwo);

            System.out.println(playerTwo.getName() + "'s turn: ");
            System.out.println("1. Attack \n2. Special Move\n3. Heal");

            int playerTwoChoice = input.nextInt();
            input.nextLine();

            makeSelection(playerTwo, playerOne, playerTwoChoice);
        }
        
    }

    public static void makeSelection(Adventurer player, Adventurer enemy, int choice) {
        if (choice == 1) {
            System.out.println(player.attack(enemy));
        } else if (choice == 2) {
            System.out.println(player.specialAttack(enemy));
        } else {
            System.out.println(player.support());
        }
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

    public static void display(Adventurer player) {
        System.out.println(player.getName() + ":");
        System.out.println("HP: " + player.getHP() + "/" + player.getmaxHP());
        System.out.println(player.getSpecialName() + ": " + player.getSpecial() + "/" + player.getSpecialMax());
        System.out.println();
    }
}
