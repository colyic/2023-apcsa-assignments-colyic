import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class PartTwo {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\colyi\\OneDrive\\Documents\\APCS\\apcsa-assignments-colyic\\classwork\\20_advent_calendar_2016\\day_04\\input.txt");
        
        try {
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {
                String line = input.nextLine(); 
                String newLine = line.substring(0, line.length() - 10);

                String output = "";
                int sectorID = Integer.parseInt(line.substring(line.length() - 10, line.length() - 7));
                int shift = sectorID % 26;

                for(int i = 0; i < newLine.length(); i++) {
                    if (line.charAt(i) == '-') {
                        output += " ";
                    } else {
                        int position = newLine.charAt(i) - 'a';
                        int newPosition = (position + shift) % 26;
                        char newChar = (char) ('a' + newPosition);
                        output += newChar;
                    }
                }

                if (output.contains("north")) {
                    System.out.println(output + " " + sectorID);
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
