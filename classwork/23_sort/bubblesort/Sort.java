import java.util.Arrays;
import java.util.Random;

public class Sort {
    public static void main(String[] args) {
        Random rand = new Random();
        // int[] arr = {rand.nextInt(100), rand.nextInt(100), rand.nextInt(100), rand.nextInt(100), rand.nextInt(100)};
        int[] arr = {2, 7, 3, 1, 8, 3};

        System.out.println(Arrays.toString(arr));
        BubbleSort(arr);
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
}
