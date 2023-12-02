import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class DayFour {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\colyi\\OneDrive\\Documents\\APCS\\apcsa-assignments-colyic\\classwork\\20_advent_calendar_2016\\day_04\\input.txt");
        
        try {
            Scanner input = new Scanner(file);
            int sum = 0;

            while (input.hasNextLine()) {
                String line = input.nextLine(); 
                HashMap<String, Integer> count = new HashMap<String, Integer>();
                ArrayList<Object[]> arr = new ArrayList<>();
                
                for (int i = 0; i < line.length() - 11; i++) {
                    String letter = "" + line.charAt(i);
                    
                    if (count.containsKey(letter)) {
                        count.put(letter, count.get(letter) + 1);
                    } else {
                        count.put(letter, 1);
                    }
                    
                    count.remove("-");
                }

                for (HashMap.Entry<String, Integer> entry : count.entrySet()) {
                    if (arr.size() == 0) {
                        arr.add(new Object[]{entry.getKey(), entry.getValue()});
                    } else {
                        boolean cond = true;
                        for (int i = 0; i < arr.size(); i++) {
                            String key = (String) arr.get(i)[0];
                            int value = (int) arr.get(i)[1];

                            if (entry.getValue() > value) {
                                arr.add(i, new Object[]{entry.getKey(), entry.getValue()});
                                cond = false;
                                break;
                            } 
                            // else if (entry.getValue() == value) {
                            //     if (key.compareTo(entry.getKey()) > 0) {
                            //         arr.add(i, new Object[]{entry.getKey(), entry.getValue()});
                            //         break;
                            //     }
                            // }
                        }

                        if (cond == true) {
                            arr.add(new Object[]{entry.getKey(), entry.getValue()});
                        }
                    }
                }

                String checkSum = line.substring(line.length() - 6, line.length() - 1);
                int sectorID = Integer.parseInt(line.substring(line.length() - 10, line.length() - 7));

                String newCheckSum = "";

                for (int i = 0; i < arr.size(); i++) {
                    newCheckSum += arr.get(i)[0];
                }

                // for (int i = 0; i < arr.size(); i++) {
                //     System.out.println(Arrays.toString(arr.get(i)));
                // }

                System.out.println(checkSum);
                System.out.println(newCheckSum);

                boolean bool = true;

                for (int i = 0; i < checkSum.length(); i++) {
                    if(checkSum.charAt(i) != newCheckSum.charAt(i)) {
                        bool = false;
                    }
                }

                if (bool == true) {
                    System.out.println("ADDED");
                    sum += sectorID;
                }
            }
            System.out.println(sum);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
