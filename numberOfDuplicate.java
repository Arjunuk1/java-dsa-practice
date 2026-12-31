import java.util.HashSet;
import java.util.Set;

public class numberOfDuplicate {
    /**
     * Counts duplicate values across the entire array.
     *
     * @param arr array to inspect
     * @return number of repeated values beyond their first occurrence
     * @throws IllegalArgumentException if the array is null
     */
    public static int numberduplicate(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        return numberduplicate(arr, arr.length);
    }

    /**
     * Counts duplicate values among the first n array elements.
     *
     * @param arr array to inspect
     * @param n number of elements to inspect, from zero through {@code arr.length}
     * @return number of repeated values beyond their first occurrence
     * @throws IllegalArgumentException if the array is null or {@code n} is out of range
     * @implNote Runs in O(n) time and uses O(n) additional space.
     */
    public static int numberduplicate(int[] arr, int n) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }
        if (n < 0 || n > arr.length) {
            throw new IllegalArgumentException("n must be between 0 and arr.length");
        }
        if (n == 0) {
            return 0;
        }

        Set<Integer> seen = new HashSet<>();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!seen.add(arr[i])) {
                count++;
            }
        }
        return count;
    }
}
