import java.util.*;

public class secondLargest {

    static int getSecondLargest(int arr[]){
        int n = arr.length;
        if (n < 2) {
            return -1;
        }

        int[] sorted = Arrays.copyOf(arr, n);
        Arrays.sort(sorted);

        for(int i = n - 2;i >= 0;i--){
            if(sorted[i] != sorted[n-1]){
                return sorted[i];
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {5, 6, 4, 9, 54, 20, 54};
        System.out.print(getSecondLargest(arr));
    }
}
