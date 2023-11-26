import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DaySix {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\colyi\\Documents\\APCS\\apcsa-assignments-colyic\\classwork\\20_advent_calendar_2016\\day_06\\input.txt");
        
        try {
            String result = "";
            ArrayList<String[]> arr = new ArrayList<String[]>();
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {          
                String line = input.nextLine();
                String[] insideArr = new String[8];

                for (int i = 0; i < line.length(); i++) {
                    insideArr[i] = "" + line.charAt(i);
                }
                arr.add(insideArr);
            }

            for (int i = 0; i < 8; i++) {
                int maxValue = 0;
                String key = "";
                HashMap<String, Integer> count = new HashMap<String, Integer>();

                for (int j = 0; j < arr.size(); j++) {
                    String letter = arr.get(j)[i];

                    if (count.containsKey(letter)) {
                        count.put(letter, count.get(letter) + 1);
                    } else {
                        count.put(letter, 1);
                    }
                }

                for (HashMap.Entry<String, Integer> entry : count.entrySet()) {
                    if (maxValue < entry.getValue().intValue()) {
                        maxValue = entry.getValue();
                        key = entry.getKey();
                    }
                }
                result += key;
            }
            System.out.println(result);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
