class Solution {
  public static int longestMountain(int arr[]) {
    if (arr.length < 3)
        return 0;

    int ans = 0;

    for (int i = 0; i < arr.length - 2; i++) {

        if (arr[i] < arr[i + 1]) {

            int st = i;
            int temp = i;

            // Increasing part
            while (temp < arr.length - 1 && arr[temp] < arr[temp + 1]) {
                temp++;
            }

            // Peak ke baad decreasing hona zaroori hai
            if (temp == arr.length - 1 || arr[temp] <= arr[temp + 1]) {
                i = temp;
                continue;
            }

            // Decreasing part
            while (temp < arr.length - 1 && arr[temp] > arr[temp + 1]) {
                temp++;
            }

            int end = temp;

            ans = Math.max(ans, end - st + 1);

            i = end - 1;
        }
    }

    return ans;
}
}