public class secondLargest {

    /**
     * Returns the second-largest distinct array value, or {@code -1} if none exists.
     *
     * @param arr values to inspect
     * @return the second-largest distinct value, or {@code -1} when the array has fewer
     *         than two distinct values
     */
    static int getSecondLargest(int arr[]){
        int largest = 0;
        int secondLargest = 0;
        boolean hasLargest = false;
        boolean hasSecondLargest = false;

        for (int value : arr) {
            if (!hasLargest || value > largest) {
                if (hasLargest) {
                    secondLargest = largest;
                    hasSecondLargest = true;
                }
                largest = value;
                hasLargest = true;
            } else if (value < largest && (!hasSecondLargest || value > secondLargest)) {
                secondLargest = value;
                hasSecondLargest = true;
            }
        }

        return hasSecondLargest ? secondLargest : -1;
    }
    public static void main(String[] args) {
        int arr[] = {5, 6, 4, 9, 54, 20, 54};
        System.out.print(getSecondLargest(arr));
    }
}
