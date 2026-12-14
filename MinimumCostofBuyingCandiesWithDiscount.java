import java.util.Arrays;

public class MinimumCostofBuyingCandiesWithDiscount {
        public int minimumCost(int[] cost) {
        int[] sortedCost = cost.clone();
        Arrays.sort(sortedCost);
        int totalCost = 0;
        int n = sortedCost.length;

        for (int i = n - 1; i >= 0; i -= 3) {
            totalCost += sortedCost[i];
            if (i - 1 >= 0) {
                totalCost += sortedCost[i - 1];
            }
        }

        return totalCost;
    }
}
