import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Collections;
import java.util.HashMap;

public class DaySix {
    public static void main(String[] args) {
        File file = new File("/home/students/2025/cchen51/Documents/APCS/apcsa-assignments-colyic/classwork/20_advent_calendar_2016/day_06/input.txt");
        
        try {
            String result = "";
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {          
                HashMap<String, Integer> count = new HashMap<String, Integer>();      
                String line = input.nextLine();

                for (int i = 0; i < line.length(); i++) {
                    if (count.containsKey(line.substring(i, i + 1))) {
                        count.put(line.substring(i, i + 1), count.get(line.substring(i, i + 1) + 1));
                    } else {
                        count.put(line.substring(i, i + 1), 1);
                    }
                }

                int value = Collections.max(count.values());
                
                for (String str : count.keySet()) {
                    if (count.get(str) == value) {
                        result += str;
                        break;
                    }
                }
            }
            System.out.println(result);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
