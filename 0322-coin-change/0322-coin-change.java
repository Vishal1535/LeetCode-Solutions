class Solution {
    public static long Helper(int idx, int arr[], long dp[][], int amount) {
        if (idx == arr.length) {
            if (amount == 0)
                return 0;
            else
                return Integer.MAX_VALUE;
        }
        if (dp[idx][amount] != -1)
            return dp[idx][amount];

        long skip = (long) Helper(idx + 1, arr, dp, amount);
        if (amount < arr[idx])
            return skip;
        long pick = 1 + (long) Helper(idx, arr, dp, amount - arr[idx]);
        return dp[idx][amount] = Math.min(skip, pick);

    }

    public int coinChange(int[] arr, int amount) {
        long dp[][] = new long[arr.length][amount + 1];
        for (int i = 0; i < arr.length; i++) {
            Arrays.fill(dp[i], -1);
        }

        long ans = Helper(0, arr, dp, amount);
        if (ans >= Integer.MAX_VALUE)
            return -1;
        return (int) ans;
    }
}