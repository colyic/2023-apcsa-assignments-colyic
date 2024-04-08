import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class Maze {
    public static void main(String[] args) {
        // System.out.println(Arrays.deepToString(returnFile("classwork/26_maze/maze1.txt")));
        // toArrays("classwork/26_maze/maze1.txt");
        returnFile("classwork/26_maze/maze1.txt");
    }
    
    public static String[][] returnFile(String str) {
        try {
            File file = new File(str);
            Scanner input = new Scanner(file);

            input.useDelimiter("\\Z");
            String[] line = input.next().split("\n");

            String[][] output = new String[line.length][line[0].length()];

            for (int i = 0; i < output.length; i++) {
                output[i] = line[i].split("");
                System.out.println(output[i].length);
                System.out.println(Arrays.toString(output[i]));
            }

            return output;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void toArrays(String str) {
        String[][] arr = returnFile(str);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }
    }

    public static void toString(String str) {
        String[][] arr = returnFile(str);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]);

                if (j == arr[0].length - 1) {
                    System.out.println();
                }
            }
        }
    }
}
