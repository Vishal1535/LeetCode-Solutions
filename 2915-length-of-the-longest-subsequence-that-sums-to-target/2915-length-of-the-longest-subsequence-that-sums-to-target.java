class Solution {
    public static long Helper(int idx, List<Integer> arr, int dp[][], int target) {

        if (target == 0)
            return 0;

        if (idx == arr.size())
            return Integer.MIN_VALUE;

        if (dp[idx][target] != -1)
            return dp[idx][target];

        // Skip
        long skip = Helper(idx + 1, arr, dp, target);

        // Pick
        long pick = Integer.MIN_VALUE;

        if (arr.get(idx) <= target) {

            long next = Helper(
                    idx + 1,
                    arr,
                    dp,
                    target - arr.get(idx));

            if (next != Integer.MIN_VALUE) {
                pick = 1 + next;
            }
        }

        // Maximum length
        long ans = Math.max(skip, pick);

        dp[idx][target] = (int) ans;

        return ans;
    }

    public int lengthOfLongestSubsequence(List<Integer> arr, int target) {

        int dp[][] = new int[arr.size()][target + 1];

        for (int i = 0; i < arr.size(); i++) {
            Arrays.fill(dp[i], -1);
        }

        long ans = Helper(0, arr, dp, target);

        if (ans == Integer.MIN_VALUE)
            return -1;

        return (int) ans;
    }
}