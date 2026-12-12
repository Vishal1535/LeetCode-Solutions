class Solution {
    public static int Helper(int idx, int arr[], int dp[][], int amount) {
        if (idx == arr.length) {
            if (amount == 0)
                return 1;
            return 0;
        }
        if (dp[idx][amount] != -1)
            return dp[idx][amount];
        int skip = Helper(idx + 1, arr, dp, amount);
        if (amount < arr[idx])
            return skip;
        int pick = Helper(idx, arr, dp, amount - arr[idx]);
        return dp[idx][amount] = skip + pick;

    }

    public int change(int amount, int[] arr) {
        int dp[][] = new int[arr.length][amount + 1];
        for (int i = 0; i < arr.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return Helper(0, arr, dp, amount);
    }
}