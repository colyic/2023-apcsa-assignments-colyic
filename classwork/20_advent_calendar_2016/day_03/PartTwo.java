import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class PartTwo {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\colyi\\Documents\\APCS\\apcsa-assignments-colyic\\classwork\\20_advent_calendar_2016\\day_03\\input.txt");
        
        try {
            int total = 0;
            Scanner input = new Scanner(file);

            ArrayList<int[]> arr = new ArrayList<>();

            while (input.hasNextLine()) {
                String[] line = input.nextLine().trim().split("\\s+");

                int a = Integer.valueOf(line[0]);
                int b = Integer.valueOf(line[1]);
                int c = Integer.valueOf(line[2]);


                arr.add(new int[] {a, b, c});
            }

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < arr.size() - 2; j += 3) {
                    int a = arr.get(j)[i];
                    int b = arr.get(j + 1)[i];
                    int c = arr.get(j + 2)[i];

                    if ((a + b > c) && (b + c > a) && (a + c > b)) {
                        total++;
                    }
                }
            }

            System.out.println(total);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
