import java.util.Scanner;

public class largestValue {
    
    public static void main(String[] args) {
        try (Scanner scn = new Scanner(System.in)) {
            int n = scn.nextInt();
            if (n <= 0) {
                throw new IllegalArgumentException("At least one number is required");
            }

            int largest = Integer.MIN_VALUE;
            for(int i = 0;i<n;i++){
                largest = Math.max(largest, scn.nextInt());
            }

            System.out.println(largest);
        }
    }
}
