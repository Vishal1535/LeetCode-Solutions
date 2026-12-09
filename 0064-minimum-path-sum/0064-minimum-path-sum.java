class Solution {
    public static int Helper(int er,int ec,int grid[][],int m,int n,int dp[][]) {
        if (er >= m || ec >= n)
            return Integer.MAX_VALUE;
        if (er == m - 1 && ec == n - 1)
            return grid[er][ec];
        if (dp[er][ec] != -1)
            return dp[er][ec];
        dp[er][ec]=grid[er][ec]+Math.min(Helper(er+1, ec, grid, m, n, dp), Helper(er, ec+1, grid, m, n, dp));
        return dp[er][ec];
    }
    public int minPathSum(int[][] grid) {
         int m=grid.length;
        int n=grid[0].length;
        int dp[][] = new int[m][n];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[i].length; j++) {
                dp[i][j] = -1;
            }
        }
        return Helper(0, 0,grid,m,n, dp);
    }
}