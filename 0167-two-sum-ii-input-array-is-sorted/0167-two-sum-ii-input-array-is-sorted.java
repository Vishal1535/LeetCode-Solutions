class Solution {
    public int[] twoSum(int[] arr, int target) {
          int ans[] = new int[2];
    int st = 0, end = arr.length - 1;
    while (st <= end) {
      int temp = arr[end] + arr[st];
      if (temp == target && st!=end) {
        ans[0] = st + 1;
        ans[1] = end + 1;
        break;
      } else if (temp > target)
        end--;
      else
        st++;
    }
    return ans;
    }
}