import java.util.Arrays;

public class ArrayMethods {
    public static void main(String[] args) {
        int[][] arr1 = {{8, 4, 2}, {1, 0, 9}, {5, 7, 8}};
        int[][] arr2 = {{2, 4}, {1, 4, 2, 7}, {1}};

        printArray(arr1);
        printArray(arr2);

        System.out.println(findSum(arr1));
        System.out.println(findSum(arr2));

        System.out.println(Arrays.deepToString(transposeArr(arr1)));
    }

    public static void printArray(int[][] array) {
        String finalArr = "";

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (j == 0) {
                    finalArr += "[";
                } 

                finalArr += array[i][j];

                if (j != array[i].length - 1) {
                    finalArr += ", ";
                } else if (j == array[i].length - 1 && i != array.length - 1) {
                    finalArr += "], ";
                }
            }
        }
        System.out.println("[" + finalArr + "]]");
    }
    
    public static int findSum(int[][] array) {
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                sum += array[i][j];
            }
        }
        return sum;
    }

    public static int[][] transposeArr(int[][] array) {
        int[][] newArr = new int[array.length][array[0].length];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                newArr[j][i] = array[i][j];
            }
        }
        return newArr;
    }
}
