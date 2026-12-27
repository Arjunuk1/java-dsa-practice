public class missingnumber {

    /**
     * Finds the missing value from the range {@code 0..n}, assuming exactly one value is absent.
     *
     * @param arr values from the range, with one value missing
     * @param n upper bound of the inclusive range
     * @return the absent value
     */
    static int missingNumber(int arr[], int n){
        long sum = (long) n * (n + 1L) / 2;
        for(int num : arr){
            sum -= num;
        }
        return (int) sum;
    }

}
