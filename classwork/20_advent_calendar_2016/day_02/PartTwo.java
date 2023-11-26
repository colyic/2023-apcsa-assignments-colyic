import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PartTwo {
    public static void main(String[] args) {
        Object[][] keypad = {
            {null, null, 1, null, null}, 
            {null, 2, 3, 4, null},
            {5, 6, 7, 8, 9},
            {null, "A", "B", "C", null},
            {null, null, "D", null, null}
        };

        int x = 2;
        int y = 0;

        String answer = "";

        File file = new File("C:\\Users\\colyi\\Documents\\APCS\\apcsa-assignments-colyic\\classwork\\20_advent_calendar_2016\\day_02\\input.txt");
        
        try {
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {
                String line = input.nextLine();
                
                for(int i = 0; i < line.length(); i++) {
                    if ((line.substring(i, i + 1).equals("U")) && x > 0 && keypad[x - 1][y] != null) {
                        x -= 1;
                    } else if ((line.substring(i, i + 1).equals("D")) && x < 4 && keypad[x + 1][y] != null) {
                        x += 1;
                    } else if ((line.substring(i, i + 1).equals("L")) && y > 0 && keypad[x][y - 1] != null) {
                        y -= 1;
                    } else if ((line.substring(i, i + 1).equals("R")) && y < 4 && keypad[x][y + 1] != null) {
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
