public class decimalToBinary {

    /**
     * Returns the binary digits of a non-negative number as an integer.
     *
     * @throws IllegalArgumentException if {@code n} is negative
     * @throws ArithmeticException if the binary digits do not fit in an {@code int}
     */
    public int decimal(int n){
        if (n < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
        if(n < 2) return n;

        return Math.addExact(Math.multiplyExact(decimal(n / 2), 10), n % 2);
    }
}

