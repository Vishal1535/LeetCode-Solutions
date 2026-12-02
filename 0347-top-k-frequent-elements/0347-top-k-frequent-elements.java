class Solution {
     public static  class Pair implements Comparable<Pair>{
    int ele;
    int fre;
    Pair(int ele,int fre){
      this.ele=ele;
      this.fre=fre;
    }
    public int compareTo(Pair p){
      return this.fre-p.fre;
    }
  }
    public int[] topKFrequent(int[] arr, int k) {
         HashMap<Integer,Integer> mp=new HashMap<>();
    for(int i:arr)
    mp.put(i, mp.getOrDefault(i, 0)+1);
    PriorityQueue<Pair> heap=new PriorityQueue<>();
   for(var key:mp.keySet()){
    int fre=mp.get(key);
    heap.add(new Pair(key, fre));
    if(heap.size()>k)
    heap.poll();
   }
   int ans[]=new int[k];
   int idx=0;
   while(heap.size()>0){
    Pair p= heap.poll();
    ans[idx++]=p.ele;
   }
   return ans;
    }
}