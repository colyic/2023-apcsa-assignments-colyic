import java.util.Arrays;

public class Quick {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 5, 7};

        quickSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    public static void quickSort(int[] data, int start, int end) {
        int pivot = partition(data, start, end);

        if (end - start > 0) {
            partition(data, start, pivot - 1);
            partition(data, pivot + 1, end);
        }
    }

    public static int quickSelect(int[] data, int k, int start, int end) {
        int pivot = partition(data, start, end);

        if (pivot > k - 1) {
            quickSelect(data, k, start, pivot - 1);
        } else if (pivot < k - 1) {
            quickSelect(data, k, pivot + 1, end);
        }
        return data[k - 1]; 
    }

    public static int partition(int[] data, int start, int end) {
        int index = start + (int) (Math.random() * (end - start + 1));
        int pivot = data[index];

        if (index != start) {
            data[index] = data[start];
            data[start] = pivot;
        }

        int right = end;

        for (int left = start + 1; left <= end; left++) {
            if (data[left] > pivot) {
                int temp = data[right];
                data[right] = data[left];
                data[left] = temp;

                right--;
                left--;
            } 

            if (left == right) {
                data[start] = data[left];
                index = left;
                data[left] = pivot;
                return index;
            }
        }
        return -1;
    }
}
