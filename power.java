public class power {

    /**
     * Computes an integer base raised to a non-negative integer exponent.
     *
     * @throws IllegalArgumentException if {@code exp} is negative
     * @throws ArithmeticException if the result overflows an {@code int}
     */
    int power(int base, int exp) {
        if (exp < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }

        int result = 1;
        int factor = base;
        int remaining = exp;
        while (remaining > 0) {
            if ((remaining & 1) == 1) {
                result = Math.multiplyExact(result, factor);
            }
            remaining >>>= 1;
            if (remaining > 0) {
                factor = Math.multiplyExact(factor, factor);
            }
        }
        return result;
    }
}
