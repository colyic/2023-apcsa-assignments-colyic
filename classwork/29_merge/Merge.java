import java.util.Arrays;

public class Merge {
    public static void main(String[] args) {
        int[] left = {1, 5, 10, 12};
        int[] right = {6, 9};

        System.out.println(Arrays.toString(merge(left, right)));

        int[] arr = {38, 27, 43, 3, 9, 82, 10, 1};
        System.out.println(Arrays.toString(mergeSort(arr)));
    }

    public static int[] merge(int[] left, int[] right) {
        int[] sorted = new int[left.length + right.length];

        int leftIndex = 0;
        int rightIndex = 0;

        for (int i = 0; i < sorted.length; i++) {
            if (leftIndex < left.length && rightIndex < right.length) {
                if (left[leftIndex] > right[rightIndex]) {
                    sorted[i] = right[rightIndex];
                    rightIndex++;
                } else {
                    sorted[i] = left[leftIndex];
                    leftIndex++;
                }
            } else if (leftIndex == left.length) {
                sorted[i] = right[rightIndex];
                rightIndex++;
            } else {
                sorted[i] = left[leftIndex];
                leftIndex++;
            }
        }
        return sorted;
    }

    public static int[] mergeSort(int[] data) {
        if (data.length > 1) {
            int[] leftData;
            int[] rightData;

            int leftLength = 0;
            int rightLength = 0;

            for (int i = 0; i < data.length; i++) {
                if (i < data.length / 2) {
                    leftLength++;
                } else {
                    rightLength++;
                }
            }

            leftData = new int[leftLength];
            rightData = new int[rightLength];

            for (int i = 0; i < data.length; i++) {
                if (i < data.length / 2) {
                    leftData[i] = data[i];
                } else {
                    rightData[i - leftLength] = data[i];
                }
            }

            int[] left = mergeSort(leftData);
            int[] right = mergeSort(rightData);

            return merge(left, right);
        }
        return data;
    }
}
