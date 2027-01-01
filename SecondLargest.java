public class SecondLargest {

    /**
     * Returns the second-largest distinct value in the input array.
     *
     * @param arr array to inspect
     * @return the second-largest distinct value
     * @throws IllegalArgumentException if the array is null or has fewer than two distinct values
     */
    public static int secondLargestNumber(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        int largest = 0;
        int secondLargest = 0;
        boolean hasLargest = false;
        boolean hasSecondLargest = false;

        for (int num : arr) {
            if (!hasLargest || num > largest) {
                if (hasLargest) {
                    secondLargest = largest;
                    hasSecondLargest = true;
                }
                largest = num;
                hasLargest = true;
            } else if (num < largest && (!hasSecondLargest || num > secondLargest)) {
                secondLargest = num;
                hasSecondLargest = true;
            }
        }

        if (!hasSecondLargest) {
            throw new IllegalArgumentException("At least two distinct numbers are required");
        }

        return secondLargest;
    }
}
