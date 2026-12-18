
class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> mp = new HashMap<>();

        int ans = 0;
        int end = 0, st = 0;
        int maxFreq = 0;

        while (end < s.length()) {

            char ch = s.charAt(end);

            mp.put(ch, mp.getOrDefault(ch, 0) + 1);

            maxFreq = Math.max(maxFreq, mp.get(ch));

            int len = end - st + 1;

            if (len - maxFreq > k) {

                char remove = s.charAt(st);

                mp.put(remove, mp.get(remove) - 1);

                st++;
            }

            ans = Math.max(ans, end - st + 1);

            end++;
        }

        return ans;
    }
}
