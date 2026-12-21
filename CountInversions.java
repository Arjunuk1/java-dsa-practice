public class CountInversions {
        public int inversionCount(int arr[]) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array must not be null");
        }

        int count = 0;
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
