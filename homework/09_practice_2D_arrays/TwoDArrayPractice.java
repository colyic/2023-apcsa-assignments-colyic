import java.util.Arrays;

public class TwoDArrayPractice {
    public static void main(String[] args) {
        int[][] arr1 = {{8, 4, 2}, {1, 0, 9}, {5, 7, 8}}; 
        int[][] arr2 = {{1, 2, 5}, {0, 3, 6}, {7, 3, 2}}; 

        // Create test cases here.
        rowSwap(arr1, 0, 1);
        colSwap(arr2, 0, 1); 
        System.out.println(Arrays.deepToString(fillRows("Happy Halloween", 3, 4)));
        
        // Print the status of your 2D array before and after
        // invoking a method. You will need to add a print() method
        // to avoid duplicated code in your main.
    }
  
    /*
    * Swaps all values in the specified 2 rows of array.
    */
    public static void rowSwap(int[][] array, int rowAIndex, int rowBIndex) {
        int[] temp = array[rowAIndex];
        array[rowAIndex] = array[rowBIndex];
        array[rowBIndex] = temp;
        System.out.println(Arrays.deepToString(array));
    }

    /**
     * Swaps all values in the specified 2 columns of array.
     */
    public static void colSwap(int[][] array, int colAIndex, int colBIndex) {
        int[] temp = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            temp[i] = array[i][colAIndex];
        }

        for (int i = 0; i < array.length; i++) {
            array[i][colAIndex] = array[i][colBIndex];
            array[i][colBIndex] = temp[i];
        }

        System.out.println(Arrays.deepToString(array));
    }
  
    /*
     * Returns an array with the specified number of rows and columns
     * containing the characters from str in row-major order. If str.length()
     * is greater than rows * cols, extra characters are ignored. If
     * str.length() is less than rows * cols, the remaining elements in the
     * returned array contain null.

     Examples:

      String[][] result = fillRows("Happy Halloween", 3, 4);
      
      result (after method call):
      "H"     "a"     "p"     "p"
      "y"     " "     "H"     "a"
      "l"     "l"     "o"     "w"
      
      
      String[][] result = fillRows("hello", 3, 4);
      
      result (after method call):
      "h"     "e"     "l"     "l"
      "o"     null    null    null
      null    null    null    null

     */
    public static String[][] fillRows(String str, int rows, int cols) {
        String[][] arr = new String[rows][cols];
        int counter = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = "" + str.charAt(counter);
                counter++;
            }
        }
        return arr;
    }
}    