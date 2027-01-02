public class CountInversions {
        public long inversionCount(int arr[]) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        long count = 0;
        int n = arr.length;
        
        for(int i = 0;i<n;i++){
            for(int j = i + 1;j<n;j++){
                if(arr[i] > arr[j]){
                    count++;
                }
            }
        }
        return count;
    }
}
