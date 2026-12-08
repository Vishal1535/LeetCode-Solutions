class Solution {
    public static int Helper(int arr[],int dp[],int idx){
    if(idx==0)
    return arr[idx];
    if(idx==-1)
    return 0;
    if(dp[idx]!=-1)return dp[idx];
    int collect=arr[idx]+Helper(arr, dp, idx-2);
    int skip=Helper(arr, dp, idx-1);
    dp[idx]=Math.max(collect, skip);
    return dp[idx];
  }
    public int rob(int[] arr) {
        int dp[]=new int[arr.length];
  Arrays.fill(dp, -1);
  return Helper(arr,dp,arr.length-1); 
    }
}