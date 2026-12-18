import java.util.Arrays;
import java.util.Scanner;

public class KthSmallest {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int arr[] = {7,4,9,2,1,5};

            System.out.print("Enter K: ");

            int k = sc.nextInt();
            if (k < 1 || k > arr.length) {
                System.out.println("K must be between 1 and " + arr.length);
                return;
            }

            Arrays.sort(arr);

            System.out.println(k + "th Smallest = " +  arr[k-1]);
        }

    }
}