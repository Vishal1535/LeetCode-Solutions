
class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {

        int sum = 0;
        int count = 0;

        // First window ka sum
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        // First window check
        if (sum / k >= threshold) {
            count++;
        }

        // Remaining windows
        for (int i = k; i < arr.length; i++) {

            sum += arr[i];       // New element add
            sum -= arr[i - k];   // Old element remove

            if (sum / k >= threshold) {
                count++;
            }
        }

        return count;
    }
}
