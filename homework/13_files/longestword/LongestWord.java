import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LongestWord {
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\colyi\\Documents\\APCS\\apcsa-assignments-colyic\\homework\\13_files\\longestword\\my_text.txt");
            Scanner input = new Scanner(file);

            String longestWord = "";
            
            while (input.hasNext()) {
                String newStr = input.next().replaceAll("[^\\\\sa-zA-Z0-9]", "");
                if (newStr.length() > longestWord.length()) {
                    longestWord = newStr;
                }
            }
            System.out.println(longestWord);

            input.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
