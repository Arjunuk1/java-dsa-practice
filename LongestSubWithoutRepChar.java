import java.util.HashMap;
import java.util.Map;

public class LongestSubWithoutRepChar {
    public int lengthOfLongestSubstring(String s) {
        int[] codePoints = s.codePoints().toArray();
        Map<Integer, Integer> lastSeen = new HashMap<>();
        int windowStart = 0;
        int longest = 0;

        for (int i = 0; i < codePoints.length; i++) {
            Integer previousIndex = lastSeen.put(codePoints[i], i);
            if (previousIndex != null && previousIndex >= windowStart) {
                windowStart = previousIndex + 1;
            }

            longest = Math.max(longest, i - windowStart + 1);
        }

        return longest;
    }
}
