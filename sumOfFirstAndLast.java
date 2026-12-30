public class sumOfFirstAndLast {
    /**
     * Returns the first decimal digit of the absolute value of {@code n}.
     *
     * @param n number to inspect
     * @return its first digit, from 0 through 9
     */
    public int firstDigit(int n){
        long absolute = Math.abs((long) n);
        while (absolute >= 10) {
            absolute /= 10;
        }
        return (int) absolute;
    }

    /**
     * Adds the first and last decimal digits of the absolute value of {@code n}.
     *
     * @param n number whose digits are inspected
     * @return sum of its first and last digits
     */
    public int sumOfDigits(int n){
        long absolute = Math.abs((long) n);
        int last = (int) (absolute % 10);
        int first = firstDigit(n);
        return last + first;
    }
}



