import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class DayThree {
    public static void main(String[] args) {
        File file = new File("/home/students/2025/cchen51/Documents/APCS/apcsa-assignments-colyic/classwork/20_advent_calendar_2016/day_03/input.txt");
        
        try {
            int total = 0;
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {
                String[] line = input.nextLine().trim().split("\\s+");
                
                int a = Integer.valueOf(line[0]);
                int b = Integer.valueOf(line[1]);
                int c = Integer.valueOf(line[2]);

                if ((a + b > c) && (b + c > a) && (a + c > b)) {
                    total++;
                }
            }
            System.out.println(total);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
