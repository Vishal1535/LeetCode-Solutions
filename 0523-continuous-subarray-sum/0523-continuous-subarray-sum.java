
class Solution {
    public boolean checkSubarraySum(int[] arr, int k) {

        HashMap<Integer, Integer> mp = new HashMap<>();

        mp.put(0, -1);

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            int rem = sum % k;

            if (mp.containsKey(rem)) {

                if (i - mp.get(rem) >= 2)
                    return true;

            } else {
                mp.put(rem, i);
            }
        }

        return false;
    }
}
