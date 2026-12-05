import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 1346. Check if there exist i != j with arr[i] == 2 * arr[j].
 * Three ways to solve the same question: HashSet, HashMap, sort plus two pointers.
 */
public class CheckIfNAndItsDoubleExist {

    /** One pass. Remember values already seen. O(N) time, O(N) space. */
    public boolean checkIfExistWithHashSet(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            boolean doubleFits = num <= Integer.MAX_VALUE / 2 && num >= Integer.MIN_VALUE / 2;
            if ((doubleFits && seen.contains(num * 2)) || (num % 2 == 0 && seen.contains(num / 2))) {
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    /** Two passes. Remember the index so the same slot is not used twice. */
    public boolean checkIfExistWithHashMap(int[] arr) {
        Map<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            indexMap.put(arr[i], i);
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > Integer.MAX_VALUE / 2 || arr[i] < Integer.MIN_VALUE / 2) {
                continue;
            }
            int target = arr[i] * 2;
            if (indexMap.containsKey(target) && indexMap.get(target) != i) {
                return true;
            }
        }
        return false;
    }

    /**
     * Sort first. One pointer j only moves forward, because 2 * arr[i] never gets
     * smaller as i walks a sorted array. Sorting changes the array. O(N log N) time.
     */
    public boolean checkIfExistWithTwoPointers(int[] arr) {
        Arrays.sort(arr);

        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            int target = arr[i] * 2;

            while (j < arr.length && arr[j] < target) {
                j++;
            }

            if (j < arr.length && arr[j] == target && i != j) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        CheckIfNAndItsDoubleExist solution = new CheckIfNAndItsDoubleExist();
        int[][] samples = {
            {0},
            {0, 0},
            {-2, 0, 10, -19, 4, 6, -8},
            {-8, -4},
            {5},
            {1, 3, 5},
            {10, 2, 5, 3}
        };
        for (int[] sample : samples) {
            int[] copy = Arrays.copyOf(sample, sample.length);
            System.out.println(Arrays.toString(sample)
                + " hashSet=" + solution.checkIfExistWithHashSet(sample)
                + " hashMap=" + solution.checkIfExistWithHashMap(sample)
                + " twoPointers=" + solution.checkIfExistWithTwoPointers(copy));
        }
    }
}
