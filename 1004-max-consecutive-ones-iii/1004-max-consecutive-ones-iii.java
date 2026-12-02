class Solution {
    public int longestOnes(int[] arr, int k) {
         int st = 0;
    int ans = 0;
    int count = 0;
    int end = 0;
    while (end < arr.length) {
      if (arr[end] == 0)
        count++;
      if (count > k) {
        while (st < end && arr[st] != 0)
          st++;
        st++;
        count--;
      }
      ans = Math.max(ans, end - st + 1);
      end++;
    }
    return ans;
    }
}