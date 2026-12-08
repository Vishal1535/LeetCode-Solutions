class Solution {
    public static class Pair implements Comparable<Pair> {
        char ch;
        int fre;

        public Pair(char ch, int fre) {
            this.ch = ch;
            this.fre = fre;
        }

        public int compareTo(Pair p) {
            return this.fre - p.fre;
        }
    }

    public String frequencySort(String str) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (var key : mp.keySet()) {
            pq.add(new Pair(key, mp.get(key)));
        }
        StringBuilder sb = new StringBuilder();
        while (pq.size() > 0) {
            Pair p = pq.poll();
            for (int i = 0; i < p.fre; i++) {
                sb.append(p.ch);
            }
        }
        return sb.toString();
    }
}