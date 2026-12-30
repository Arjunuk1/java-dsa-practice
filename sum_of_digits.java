public class sum_of_digits {
    /**
     * Sums the decimal digits of {@code n}, keeping the sign for negative inputs.
     *
     * @param n number whose digits are summed
     * @return the signed sum of its decimal digits
     */
    public int sum(int n){
        return sum((long) n);
    }

    private int sum(long n) {
        if (n < 0) {
            return -sum(-n);
        }
        if (n < 10) {
            return (int) n;
        }
        return (int) (n % 10) + sum(n / 10);
    }
}
