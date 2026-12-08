class Solution {
    public static class Pair implements Comparable<Pair> {
    String str;
    int fre;

    public Pair(String str, int fre) {
      this.str = str;
      this.fre = fre;
    }

    public int compareTo(Pair p) {

      if (this.fre != p.fre)
        return this.fre - p.fre;

      return p.str.compareTo(this.str);
    }
  }

    public List<String> topKFrequent(String[] str, int k) {
      HashMap<String, Integer> mp = new HashMap<>();

    for (String s : str)
      mp.put(s, mp.getOrDefault(s, 0) + 1);

    PriorityQueue<Pair> pq = new PriorityQueue<>();

    for (var key : mp.keySet()) {

      pq.add(new Pair(key, mp.get(key)));

      if (pq.size() > k)
        pq.poll();
    }

    List<String> li = new ArrayList<>();

    while (pq.size() > 0) {
      Pair p = pq.poll();
      li.add(0,p.str);
    }

    

    return li;  
    }
}