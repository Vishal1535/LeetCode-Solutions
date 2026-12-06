class Solution {
    public int minCostClimbingStairs(int[] arr) {
         int dp[] = new int[arr.length + 1];
    // Arrays.fill(dp, -1);
    // return Helper(arr, arr.length, dp);
    dp[0]=0;
    dp[1]=0;
    for(int i=2;i<=arr.length;i++){
      int oneJump = arr[i-1]+dp[i-1];
    int twoJump = arr[i-2]+dp[i-2];
    dp[i]=Math.min(oneJump, twoJump);
    }
    return dp[arr.length];
    }
}