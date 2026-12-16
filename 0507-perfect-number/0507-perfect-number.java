class Solution {
    public boolean checkPerfectNumber(int n) {
        long sum=0;
        for(int i=1;i<n;i++)
       if(n%i==0)
        sum+=i;
        if(n==sum)
        return true;
        return false;
    }
}