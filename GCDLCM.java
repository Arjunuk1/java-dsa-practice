import java.util.Scanner;

public class GCDLCM {
    public static long gcd(long a, long b) {
        long x = Math.abs(a);
        long y = Math.abs(b);

        while (y != 0) {
            long remainder = x % y;
            x = y;
            y = remainder;
        }
        return x;
    }

    public static long lcm(long a, long b) {
        long gcd = gcd(a, b);
        return gcd == 0 ? 0 : Math.abs((a / gcd) * b);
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
