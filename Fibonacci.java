public class Fibonacci {
    private static final int SEQUENCE_LENGTH = 12;

    /**
     * Returns the nth Fibonacci number, starting with fibo(0) = 0.
     *
     * @param n zero-based position in the sequence
     * @return the Fibonacci number at position n
     * @throws IllegalArgumentException if n is negative
     * @throws ArithmeticException if the result exceeds the int range
     */
    public int fibo(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        if (n < 2) {
            return n;
        }

        int previous = 0;
        int current = 1;
        for (int i = 2; i <= n; i++) {
            final int next = Math.addExact(previous, current);
            previous = current;
            current = next;
        }
        return current;
    }

    public static void main(String[] args) {
        final Fibonacci fibonacci = new Fibonacci();
        System.out.println("Fibonacci sequence:");
        for (int i = 0; i < SEQUENCE_LENGTH; i++) {
            System.out.println("F(" + i + ") = " + fibonacci.fibo(i));
        }
    }
}