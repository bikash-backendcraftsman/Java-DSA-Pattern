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
     * Sort, then walk. A double that is larger sits to the right, so that pointer only
     * moves forward. A double that is smaller (negatives) sits to the left, so a second
     * pointer walks that side and also only moves forward. Zeros match another zero.
     * Sorting changes the array. O(N log N) time.
     */
    public boolean checkIfExistWithTwoPointers(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int left = 0;
        int right = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                if (i + 1 < n && arr[i + 1] == 0) {
                    return true;
                }
                continue;
            }
            long target = 2L * arr[i];
            if (target > arr[i]) {
                if (right <= i) {
                    right = i + 1;
                }
                while (right < n && arr[right] < target) {
                    right++;
                }
                if (right < n && arr[right] == target) {
                    return true;
                }
            } else {
                while (left < i && arr[left] < target) {
                    left++;
                }
                if (left < i && arr[left] == target) {
                    return true;
                }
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
