
class Solution {
    public int mySqrt(int x) {

        int ans = 0;
        int st = 0;
        int end = x;

        while (st <= end) {

            int mid = st + (end - st) / 2;

            long sqr = (long) mid * mid;

            if (sqr == x) {
                return mid;
            }
            else if (sqr > x) {
                end = mid - 1;
            }
            else {
                ans = mid;
                st = mid + 1;
            }
        }

        return ans;
    }
}
