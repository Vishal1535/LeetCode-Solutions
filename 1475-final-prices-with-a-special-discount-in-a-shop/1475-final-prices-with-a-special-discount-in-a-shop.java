class Solution {
    public int[] finalPrices(int[] arr) {
         int ans[] = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        st.push(arr[arr.length - 1]);
        ans[arr.length - 1] = arr[arr.length - 1];
        for (int i = arr.length - 2; i >= 0; i--) {
            while (st.size() > 0 && st.peek() > arr[i])
                st.pop();
            if (st.size() == 0) {
                ans[i] = arr[i];
            } else {
                ans[i] = arr[i] - st.peek();
            }
            st.push(arr[i]);
        }
        return ans;
    }
}