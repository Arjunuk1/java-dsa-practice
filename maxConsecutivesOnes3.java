public class maxConsecutivesOnes3 {
        /**
         * Finds the longest run of ones possible by flipping at most {@code k} zeroes.
         *
         * @param nums binary array to inspect
         * @param k maximum number of zeroes that may be flipped
         * @return length of the longest possible run
         */
        public int longestOnes(int[] nums, int k) {
        int j = 0;
        int flipped = 0;
        int res = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) flipped++;
            while (flipped > k) {
                if (nums[j] == 0) flipped--;
                j++;
            }
            res = Math.max(res, i - j + 1);
        }

        return res;
    }
}
