class Solution {
    public int lengthOfLongestSubstring(String str) {
        int ans = 0;
    int st = 0;
    HashSet<Character> hs = new HashSet<>();
    for (int i = 0; i < str.length(); i++) {
      char ch = str.charAt(i);
      if (!hs.contains(ch))
        hs.add(ch);
      else {

        while (st < i && ch != str.charAt(st)) {
          hs.remove(str.charAt(st));
          st++;

        }
        hs.add(str.charAt(st));
        st++;
      }
      ans = Math.max(ans, i - st + 1);
    }

    return ans;

    }
}