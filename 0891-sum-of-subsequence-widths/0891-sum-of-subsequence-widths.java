
class Solution {
    public int sumSubseqWidths(int[] nums) {
        Arrays.sort(nums);

        long mod = 1000000007;
        long ans = 0;
        long pow = 1;

        for (int i = 0; i < nums.length; i++) {
            ans = (ans + nums[i] * (pow - 1)) % mod;
            pow = (pow * 2) % mod;
        }

        pow = 1;

        for (int i = nums.length - 1; i >= 0; i--) {
            ans = (ans - nums[i] * (pow - 1)) % mod;
            pow = (pow * 2) % mod;
        }

        return (int) ((ans + mod) % mod);
    }
}
