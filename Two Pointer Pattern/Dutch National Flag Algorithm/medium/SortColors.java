public class SortColors {
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0};
        sortColors(nums);
        for (int value : nums) {
            System.out.print(value + " ");
        }
    }

    private static void sortColors(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
        int idx = 0;

        while (idx <= end) {
            if (nums[idx] == 0) {
                swap(nums, idx, start);
                start++;
                idx++;
            } else if (nums[idx] == 2) {
                swap(nums, idx, end);
                end--;
            } else {
                idx++;
            }
        }
    }

    public static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
