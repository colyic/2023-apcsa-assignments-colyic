import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class DayFour {
    public static void main(String[] args) {
        File file = new File("/home/students/2025/cchen51/Documents/APCS/apcsa-assignments-colyic/classwork/20_advent_calendar_2016/day_04/input.txt");
        
        try {
            Scanner input = new Scanner(file);
            int sum = 0;

            while (input.hasNextLine()) {
                String line = input.nextLine();
                HashMap<String, Integer> count = new HashMap<String, Integer>();
                
                for (int i = 0; i < line.length() - 11; i++) {
                    String letter = "" + line.charAt(i);
                    
                    if (count.containsKey(letter)) {
                        count.put(letter, count.get(letter) + 1);
                    } else {
                        count.put(letter, 1);
                    }
                    
                    count.remove("-");
                }

                TreeMap<String, Integer> sorted = new TreeMap<>();
                sorted.putAll(count);
            
                System.out.println(sorted);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
