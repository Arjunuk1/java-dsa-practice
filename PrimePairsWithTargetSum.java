import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrimePairsWithTargetSum {
    private int[] prime;

    private void sieve(int limit) {
        prime = new int[limit + 1];
        Arrays.fill(prime, 1);
        prime[0] = 0;
        if (limit >= 1) {
            prime[1] = 0;
        }
        for (int i = 2; i * i <= limit; i++) {
            if (prime[i] == 1) {
                for (int j = i * i; j <= limit; j += i) {
                    prime[j] = 0;
                }
            }
        }
    }

    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> ans = new ArrayList<>();
        if (n < 4) {
            return ans;
        }

        sieve(n);
        int l = 2;
        int r = n - 1;
        while (l <= r) {
            if (prime[l] == 0) {
                l++;
                continue;
            }
            if (prime[r] == 0) {
                r--;
                continue;
            }
            if (l + r == n) {
                List<Integer> temp = new ArrayList<>();
                temp.add(l);
                temp.add(r);
                ans.add(temp);
                l++;
                r--;
            }
            else if (l + r < n) {
                l++;
            }
            else {
                r--;
            }
        }
        return ans;
    }
}
