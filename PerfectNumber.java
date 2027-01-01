import java.util.Scanner;

public class PerfectNumber {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a positive integer: ");

            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Please enter a positive integer");
                return;
            }

            if (isPerfectNumber(n)) {
                System.out.println("Perfect Number");
            } else {
                System.out.println("Not Perfect Number");
            }
        }
    }

    /**
     * Checks whether a number equals the sum of its positive divisors excluding itself.
     * The value 1 is not perfect because it has no proper divisors.
     *
     * @param n number to check
     * @return true when n is a perfect number
     */
    public static boolean isPerfectNumber(int n) {
        if (n <= 1) {
            return false;
        }

        long sum = 1;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                final int pairedDivisor = n / i;
                sum += i;
                if (i != pairedDivisor) {
                    sum += pairedDivisor;
                }
                if (sum > n) {
                    return false;
                }
            }
        }

        return sum == n;
    }
}