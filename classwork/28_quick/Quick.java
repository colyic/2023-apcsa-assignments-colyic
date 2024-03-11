public class Quick {
    public static void main(String[] args) {
        int[] arr = {10, 2, 1, 6, 7, 2, 3};

        System.out.println(quickSelect(arr, 2, 0, arr.length - 1));
    }
    public static int quickSelect(int[] data, int k, int start, int end) {
        int pivot = partition(data, start, end);

        if (pivot >= k) {
            quickSelect(data, k, start, k - 1);
        } else if (pivot <= k) {
            quickSelect(data, k, k, end);
        }
        return k - 1;
    }

    public static int partition(int[] data, int start, int end) {
        int index = (int) (Math.random() * data.length);
        int pivot = data[index];

        if (index != 0) {
            data[index] = data[start];
            data[0] = pivot;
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
                data[0] = data[left];
                index = left;
                data[left] = pivot;
                return index;
            }
        }
        return -1;
    }
}
