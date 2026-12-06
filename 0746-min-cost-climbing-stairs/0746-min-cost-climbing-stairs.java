class Solution {
    public static int Helper(int arr[], int idx, int dp[]) {
        if (idx == 0 || idx == 1)
            return 0;
        if (dp[idx] != -1)
            return dp[idx];
        int oneJump = arr[idx - 1] + Helper(arr, idx - 1, dp);
        int twoJump = arr[idx - 2] + Helper(arr, idx - 2, dp);
        dp[idx] = Math.min(oneJump, twoJump);
        return dp[idx];
    }

    public int minCostClimbingStairs(int[] arr) {
        int dp[] = new int[arr.length + 1];
        Arrays.fill(dp, -1);
        return Helper(arr, arr.length, dp);
    }
}