import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Maze {
    public static void main(String[] args) {
        // System.out.println(Arrays.deepToString(returnFile("classwork/26_maze/maze1.txt")));
        returnFile("classwork/26_maze/maze1.txt");
    }
    
    public static void returnFile(String str) {
        try {
            File file = new File(str);
            Scanner input = new Scanner(file);
            input.useDelimiter("\\Z");
            // String line = input.split("\n");
            // String content = input.next();
            
            // while (input.hasNextLine()) {
            //     String[] line = input.next().split(" ");
            //     arr.add(line);
            // }

            // String[][] array = new String[arr.size()][arr.get(0).length];

            // for (int i = 0; i < array.length; i++) {
            //     array[i] = arr.get(i);
            // }

            // return array;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            // return null;
        }
    }
}
