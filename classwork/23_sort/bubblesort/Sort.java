import java.util.Arrays;
import java.util.Random;

public class Sort {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] arr = {rand.nextInt(100), rand.nextInt(100), rand.nextInt(100), rand.nextInt(100), rand.nextInt(100)};
        // int[] arr = {3, 2, 1};

        System.out.println(Arrays.toString(arr));
        InsertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void BubbleSort(int[] data) {
        boolean swapped = false;

        for (int i = 1; i < data.length; i++) {
            if (data[i - 1] > data[i]) {
                int placeholder = data[i - 1];

                data[i - 1] = data[i];
                data[i] = placeholder;

                swapped = true;
            } 

            if (swapped == true && i == data.length - 1) {
                i = 0;
                swapped = false;
            }
        }
    }

    public static void SelectionSort(int[] data) {
        int index = 0;
        int min = data[index];
        int minIndex = index;

        for (int i = 0; i < data.length; i++) {
            if (min > data[i]) {
                min = data[i];
                minIndex = i;
            }
            
            if (i == data.length - 1) {
                int placeholder = data[index];

                data[index] = min;
                data[minIndex] = placeholder;

                index++;
                i = index;

                min = data[index];
                System.out.println(Arrays.toString(data));
            }
        }
    }

    public static void InsertionSort(int[] data) {
        for (int i = 0; i < data.length; i++) {
            int key = data[i];

            for (int j = 0; j < i; j++) {
                if (key < data[j]) {
                    for (int x = i; x > j; x--) {
                        data[x] = data[x - 1];
                    }

                    data[j] = key;
                    break;
                }
            }
        }
    }
}
