import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DayTwo {
    public static void main(String[] args) {
        int[][] keypad = {
            {1, 2, 3}, 
            {4, 5, 6}, 
            {7, 8, 9}
        };

        int x = 1;
        int y = 1;

        String answer = "";

        File file = new File("C:\\Users\\colyi\\Documents\\APCS\\apcsa-assignments-colyic\\classwork\\20_advent_calendar_2016\\day_02\\input.txt");
        
        try {
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {
                String line = input.nextLine();
                
                for(int i = 0; i < line.length(); i++) {
                    if ((line.substring(i, i + 1).equals("U")) && x > 0) {
                        x -= 1;
                    } else if ((line.substring(i, i + 1).equals("D")) && x < 2) {
                        x += 1;
                    } else if ((line.substring(i, i + 1).equals("L")) && y > 0) {
                        y -= 1;
                    } else if ((line.substring(i, i + 1).equals("R")) && y < 2) {
                        y += 1;
                    }
                    System.out.println(x + " " + y);
                }
                answer += keypad[x][y];
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        System.out.println(answer);   
    }
}
