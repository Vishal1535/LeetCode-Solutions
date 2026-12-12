class Solution {
   public static boolean Helper(int idx, int arr[], int dp[][], int target) {
        if (idx == arr.length) {
            if (target == 0)
                return true;
            return false;
        }
        if (dp[idx][target] != -1) {
            if (dp[idx][target] == 1)
                return true;
            return false;
        }
        boolean skip = Helper(idx + 1, arr, dp, target);
        if(arr[idx]>target) return skip;
        boolean pick = Helper(idx + 1, arr, dp, target - arr[idx]);
        boolean ans = skip || pick;
        dp[idx][target] = ans ? 1 : 2;
        return ans;

    }


    public boolean canPartition(int[] arr) {
         int sum = 0;
        for (int i : arr)
            sum += i;
        if (sum % 2 != 0)
            return false;
        int target = sum / 2;
        int dp[][] = new int[arr.length][target + 1];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1);
        }
        return Helper(0, arr, dp, target);
    }
}