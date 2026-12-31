import java.util.HashMap;

public class SumofUniqueElements {
    /**
     * Sums values that occur exactly once in the input.
     *
     * @param nums values to inspect
     * @return the sum of values with a frequency of one
     * @throws IllegalArgumentException if {@code nums} is null
     * @throws ArithmeticException if the sum overflows an {@code int}
     */
    public int sumOfUnique(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("nums must not be null");
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int sum = 0;

        for (int num : nums) {
            if (map.get(num) == 1) {
                sum = Math.addExact(sum, num);
            }
        }
        return sum;
    }
}
