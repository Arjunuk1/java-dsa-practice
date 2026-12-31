public class SmallestIndexWithDigitSumEqualtoIndex {
    /**
     * Finds the first index whose value's digit sum equals the index.
     *
     * @return the first matching index, or {@code -1} if none exists
     */
    public int smallestIndex(int[] nums) {
        if (nums == null) {
            throw new IllegalArgumentException("nums must not be null");
        }

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            long num = Math.abs((long) nums[i]);

            while (num > 0) {
                sum += (int) (num % 10);
                num /= 10;
            }

            if (sum == i) {
                return i;
            }
        }
        return -1;
    }
}
