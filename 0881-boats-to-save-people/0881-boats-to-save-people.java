class Solution {
    public int numRescueBoats(int[] arr, int limit) {
          int count = 0;
        Arrays.sort(arr);
        int st = 0, end = arr.length - 1;
        while (st <= end) {
            if (arr[st] + arr[end] <= limit) {
                st++;
                end--;
            } else
                end--;
            count++;
        }
        return count; 
    }
}