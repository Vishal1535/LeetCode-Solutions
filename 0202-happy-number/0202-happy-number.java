class Solution {
    public boolean isHappy(int n) {
        while (n >= 10) {
            int sum = 0;
            while (n > 0) {
                int temp = n % 10;
                sum += temp * temp;
                n /= 10;
            }
            n = sum;
        }
        // System.out.println(n);
        if(n==1||n==7)
        return true;
        return false;
    }
}