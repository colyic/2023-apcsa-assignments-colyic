import java.util.Arrays;

public class Partition {
    public static void main(String[] args) {
        int[] arr = {1, 5, 7, 2, 4};

        System.out.println(partition(arr, 0, arr.length - 1));
    }    

    public static int partition(int[] data, int start, int end) {
        int index = (int) (Math.random() * data.length);
        int pivot = data[index];
        System.out.println("pivot: " + pivot);

        if (index != 0) {
            data[index] = data[start];
            data[0] = pivot;
        }

        int left = start + 1;
        int right = end;

        for (int i = left; i <= right; i++) {
            if (data[i] > pivot) {
                int temp = data[right];
                data[right] = data[i];
                data[i] = temp;
                right--;
            } else {
                left++;
            }

            if (left == right) {
                data[0] = data[left];
                index = left;
                data[index] = pivot;
                System.out.println(Arrays.toString(data));
                return index;
            }
        }
        return index;
    }
}
