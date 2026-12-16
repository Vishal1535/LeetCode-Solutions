class Solution {
     public static int Helper(String text1, int idx1, String text2, int idx2,int dp[][]) {
        if (idx1 == -1 || idx2 == -1)
            return 0;
            if(dp[idx1][idx2]!=-1)return dp[idx1][idx2];
        if (text1.charAt(idx1) == text2.charAt(idx2))
            return dp[idx1][idx2]= 1 + Helper(text1, idx1 - 1, text2, idx2 - 1,dp);
        else {
            return dp[idx1][idx2]= Math.max(Helper(text1, idx1 - 1, text2, idx2,dp), Helper(text1, idx1, text2, idx2 - 1,dp));
        }
    }
    public int longestCommonSubsequence(String text1, String text2) {
         int dp[][]=new int[text1.length()][text2.length()];
        for(int i=0;i<dp.length;i++){
            Arrays.fill(dp[i], -1);
        }
        return Helper(text1, text1.length() - 1, text2, text2.length() - 1,dp);
    }
}