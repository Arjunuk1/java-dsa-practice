import java.math.BigInteger;
import java.util.Scanner;

public class GCDLCM {
    /**
     * Computes the greatest common divisor of the absolute values of two numbers.
     *
     * @return a non-negative GCD, or 0 when both inputs are 0
     * @throws ArithmeticException if the GCD cannot be represented as a {@code long}
     */
    public static long gcd(long a, long b) {
        return BigInteger.valueOf(a).abs()
                .gcd(BigInteger.valueOf(b).abs())
                .longValueExact();
    }

    /**
     * Computes the least common multiple of two numbers.
     *
     * @return a non-negative LCM, or 0 when either input is 0
     * @throws ArithmeticException if the LCM cannot be represented as a {@code long}
     */
    public static long lcm(long a, long b) {
        BigInteger first = BigInteger.valueOf(a).abs();
        BigInteger second = BigInteger.valueOf(b).abs();
        if (first.signum() == 0 || second.signum() == 0) {
            return 0;
        }
        return first.divide(first.gcd(second))
                .multiply(second)
                .longValueExact();
    }

    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int a = scn.nextInt();
            int b = scn.nextInt();

            System.out.println(gcd(a, b));
            System.out.println(lcm(a, b));
        }
    }
}
