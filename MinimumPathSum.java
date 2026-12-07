import java.util.Arrays;

public class MinimumPathSum {
        public int minPathSum(int[][] grid) {
            if (grid == null || grid.length == 0 || grid[0] == null || grid[0].length == 0) {
                throw new IllegalArgumentException("Grid must not be empty");
            }
            int m = grid.length, n = grid[0].length;
            for (int[] row : grid) {
                if (row == null || row.length != n) {
                    throw new IllegalArgumentException("Grid must be rectangular");
                }
            }
        int dp[][] = new int[m][n];
        for(int i = 0;i<m;i++){
            Arrays.fill(dp[i], -1);
        }
        return F(m-1, n-1, dp, grid);
    }

    public int F(int i, int j, int[][] dp, int[][] grid){
        if(i == 0 && j == 0) return grid[0][0];
        if (i < 0 || j < 0) return (int) 1e9;
        if (dp[i][j] != -1) return dp[i][j];
        int up = grid[i][j] + F(i - 1, j, dp, grid);
        int left = grid[i][j] + F(i, j - 1, dp, grid);
        return dp[i][j] = Math.min(up, left);
    }
}
