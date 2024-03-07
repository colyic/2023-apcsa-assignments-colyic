public class Partition {
    public static void main(String[] args) {
        int[] arr = {1, 5, 7, 2, 4};

        System.out.println(partition(arr, 0, arr.length - 1));
    }    

    public static int partition(int[] data, int start, int end) {
        int index = (int) (Math.random() * data.length);
        int pivot = data[index];
        System.out.println(pivot);

        if (index != 0) {
            data[index] = data[start];
            data[0] = pivot;
        }

        int left = start + 1;
        int right = end;

        for (int i = start + 1; i <= end; i++) {
            if (data[i] > pivot) {
                int temp = data[right];
                data[right] = data[i];
                data[i] = temp;
                left++;
            }
        }
        return left;
    }
}
