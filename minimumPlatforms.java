import java.util.Arrays;

public class minimumPlatforms {
        public int minPlatform(int arr[], int dep[]) {
        if (arr == null || dep == null || arr.length != dep.length) {
            throw new IllegalArgumentException("Arrival and departure arrays must be non-null and have equal lengths");
        }

        Arrays.sort(arr);
        Arrays.sort(dep);
        int i = 0, j = 0, ans = 0,plat=0;
        while(i < arr.length){
            if(arr[i] <= dep[j]){
                i++;plat++;
                ans=Math.max(ans,plat);
            }
            else{
                plat--;j++;
            }
        }
        return ans;
    }
}
