public class MoveZero {
    public static void main(String[] args) {
        int[] nums = {4, 2, 0, 0, 8, 0, 7};
        int[] result = moveAllZeros(nums);
        for (int value : result) {
            System.out.print(value + " ");
        }
    }

    private static int[] moveAllZeros(int[] nums) {
        int start = 0; // Read pointer
        int end = 0;   // Write pointer (next available slot)

        while (start < nums.length) {
            if (nums[start] != 0) {
                // Only overwrite and clean up if the pointers are at different spots.
                if (start != end) {
                    nums[end] = nums[start]; // Move the number to the front
                    nums[start] = 0;         // Clean up the old spot
                }
                end++; // Move the write pointer forward
            }
            start++; // Always move the read pointer forward
        }

        return nums;
    }
}
