public class SumArrayRecursion {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};

        System.out.println(sumArray(arr1, 0));
    }

    public static int sumArray(int[] nums, int index) {
        if (index == nums.length - 1) {
            return nums[index];
        } else {
            return nums[index] + sumArray(nums, index + 1);
        }
    }
}
