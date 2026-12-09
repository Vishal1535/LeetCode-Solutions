class Solution {
      public static int Helper(int er, int ec, int m, int n, int dp[][]) {
        if (er >= m || ec >= n)
            return 0;
        if (er == m - 1 && ec == n - 1)
            return 1;
        if (dp[er][ec] != -1)
            return dp[er][ec];
        dp[er][ec] = Helper(er + 1, ec, m, n, dp) + Helper(er, ec + 1, m, n, dp);
        return dp[er][ec];
    }
    public int uniquePaths(int m, int n) {
         int dp[][] = new int[m][n];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                dp[i][j] = -1;
            }
        }
        return Helper(0, 0, m, n, dp);
    }
}