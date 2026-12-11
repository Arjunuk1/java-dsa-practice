public class smallestDivisibleDigitProduct {
        public int smallestNumber(int n, int t) {
        if (n < 0 || t <= 0) {
            throw new IllegalArgumentException("n must be non-negative and t must be positive");
        }

        while (true) {
            int temp = n;
            int prod = 1;

            while (temp > 0) {
                prod *= (temp % 10);
                temp /= 10;
            }

            if (prod % t == 0) {
                return n;
            }

            if (n == Integer.MAX_VALUE) {
                throw new ArithmeticException("No result within the integer range");
            }
            n++;
        }
    }
}
