import java.util.HashMap;
import java.util.Map;

public class longestsubarraywithSumK {
    public int longestSubarray(int[] arr, int k) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        Map<Long, Integer> map = new HashMap<>();
        long sum = 0;
        int maxLen = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == k) {
                maxLen = i + 1;
            }
            if (map.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - map.get(sum - k));
            }
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }
        return maxLen;
    }
}
