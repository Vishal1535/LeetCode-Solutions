class Solution {
    public int minCut(String s) {
        int n = s.length();

        boolean[][] dp = new boolean[n][n];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    if (j - i <= 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                    }
                }
            }
        }

        int[] cuts = new int[n + 1];
        Arrays.fill(cuts, Integer.MAX_VALUE);
        cuts[0] = -1;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j][i - 1]) {
                    cuts[i] = Math.min(cuts[i], cuts[j] + 1);
                }
            }
        }

        return cuts[n];
    }
}