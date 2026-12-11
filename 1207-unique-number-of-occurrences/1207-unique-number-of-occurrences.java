class Solution {
    public boolean uniqueOccurrences(int[] arr) {
          HashMap<Integer, Integer> mp = new HashMap<>();
        HashSet<Integer> hs=new HashSet<>();
       for(int i:arr){
        mp.put(i, mp.getOrDefault(i, 0)+1);
       }
       for(int i:mp.keySet()){
        int value=mp.get(i);
        if(hs.contains(value))
        return false;
        hs.add(value);
       }
       return true;
    }
}