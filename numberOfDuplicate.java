import java.util.*;

public class numberOfDuplicate {
    static int numberduplicate(int[] arr, int n) {
        if (arr == null || n < 0 || n > arr.length) {
            throw new IllegalArgumentException("Invalid array or length");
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
