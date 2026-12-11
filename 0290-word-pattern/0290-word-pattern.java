class Solution {
    public boolean wordPattern(String pattern, String s) {
         HashMap<Character, String> mp = new HashMap<>();
        HashSet<String> hs = new HashSet<>();

        String[] words = s.split(" ");

        if (pattern.length() != words.length) {
            return false;
        }

        for (int i = 0; i < pattern.length(); i++) {

            char ch = pattern.charAt(i);
            String word = words[i];

            if (mp.containsKey(ch)) {

                if (!mp.get(ch).equals(word)) {
                    return false;
                }

            } else {

                if (hs.contains(word)) {
                    return false;
                }

                mp.put(ch, word);
                hs.add(word);
            }
        }

        return true;
    }
    }
