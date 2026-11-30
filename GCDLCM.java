import java.util.Scanner;

public class GCDLCM {
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int a = scn.nextInt();
            int b = scn.nextInt();

            long x = Math.abs((long) a);
            long y = Math.abs((long) b);

            while (y != 0) {
                long temp = y;
                y = x % y;
                x = temp;
            }
            long gcd = x;
            long lcm = gcd == 0 ? 0 : Math.abs(((long) a / gcd) * b);

            System.out.println(gcd);
            System.out.println(lcm);
        }
    }
}
