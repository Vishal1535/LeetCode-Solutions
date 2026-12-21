
class Solution {
    public int numSpecialEquivGroups(String[] words) {
        HashSet<String> set = new HashSet<>();

        for (String word : words) {
            char[] even = new char[word.length()];
            char[] odd = new char[word.length()];

            int e = 0, o = 0;

            for (int i = 0; i < word.length(); i++) {
                if (i % 2 == 0) {
                    even[e++] = word.charAt(i);
                } else {
                    odd[o++] = word.charAt(i);
                }
            }

            Arrays.sort(even);
            Arrays.sort(odd);

            set.add(new String(even) + new String(odd));
        }

        return set.size();
    }
}
