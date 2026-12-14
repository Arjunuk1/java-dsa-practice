public class missingnumber {
    
    static int missingNumber(int arr[], int n){
        long sum = (long) n * (n + 1L) / 2;
        for(int num : arr){
            sum -= num;
        }
        return (int) sum;
    }

}
