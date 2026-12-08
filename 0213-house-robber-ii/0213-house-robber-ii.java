class Solution {
     public static int Helper(int arr[], int dp[], int idx) {
    if (idx == 0)
      return arr[idx];
    if (idx == -1)
      return 0;
    if (dp[idx] != -1)
      return dp[idx];
    int collect = arr[idx] + Helper(arr, dp, idx - 2);
    int skip = Helper(arr, dp, idx - 1);
    dp[idx] = Math.max(collect, skip);
    return dp[idx];
  }
    public int rob(int[] arr) {
        if(arr.length==1)
        return arr[0];
         int dp1[] = new int[arr.length - 1];
    int dp2[] = new int[arr.length - 1];
    int dp[] = new int[arr.length - 1];
    Arrays.fill(dp, -1);
    int k = 0, j = 0;
    for (int i = 0; i < arr.length; i++) {
      if (i == 0) {
        dp2[k++] = arr[i];
      } else if (i == arr.length - 1) {
        dp1[j++] = arr[i];
      } else {
        dp1[j++] = arr[i];
        dp2[k++] = arr[i];
      }
    }
    int lastSkip = Helper(dp1, dp, dp.length - 1);
    Arrays.fill(dp, -1);
    int firstSkip = Helper(dp2, dp, dp.length - 1);
    return Math.max(lastSkip, firstSkip);
        
    }
}