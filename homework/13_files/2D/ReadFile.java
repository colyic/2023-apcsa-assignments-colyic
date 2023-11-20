import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {
    public static void main(String[] args) {
        try {
            File file = new File("2d.txt");
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {
                
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
