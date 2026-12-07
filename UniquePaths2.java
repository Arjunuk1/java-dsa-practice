import java.util.Arrays;

public class UniquePaths2 {
        public int f(int i, int j, int[][] obstacleGrid, int[][] dp) {
        if (i >= 0 && j >= 0 && obstacleGrid[i][j] == 1) return 0;
        if (i == 0 && j == 0) return 1;
        if (i < 0 || j < 0) return 0;
        if (dp[i][j] != -1) return dp[i][j];

        int up = f(i - 1, j, obstacleGrid, dp);
        int left = f(i, j - 1, obstacleGrid, dp);

        return dp[i][j] = up + left;
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid == null || obstacleGrid.length == 0
                || obstacleGrid[0] == null || obstacleGrid[0].length == 0) {
            throw new IllegalArgumentException("Obstacle grid must not be empty");
        }

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        for (int[] row : obstacleGrid) {
            if (row == null || row.length != n) {
                throw new IllegalArgumentException("Obstacle grid must be rectangular");
            }
        }

        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }

        return f(m - 1, n - 1, obstacleGrid, dp);
    }
}
