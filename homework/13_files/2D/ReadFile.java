import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\colyi\\Documents\\APCS\\apcsa-assignments-colyic\\homework\\13_files\\2D\\2d.txt");
            Scanner input = new Scanner(file);
            
            String[][] array = new String[4][4];

            int i = 0;

            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] newArr = line.split(" ");
                array[i] = newArr;
                i++;
            }
            System.out.println(Arrays.deepToString(array));

            input.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
