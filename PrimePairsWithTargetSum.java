import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrimePairsWithTargetSum {
    private boolean[] sieve(int limit) {
        boolean[] prime = new boolean[limit + 1];
        Arrays.fill(prime, true);
        prime[0] = false;
        if (limit >= 1) {
            prime[1] = false;
        }
        for (int i = 2; i <= limit / i; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    prime[j] = false;
                }
            }
        }
        return prime;
    }

    public List<List<Integer>> findPrimePairs(int n) {
        List<List<Integer>> ans = new ArrayList<>();
        if (n < 4) {
            return ans;
        }

        boolean[] prime = sieve(n);
        int l = 2;
        int r = n - 1;
        while (l <= r) {
            if (!prime[l]) {
                l++;
                continue;
            }
            if (!prime[r]) {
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
