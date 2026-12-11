class Solution {
    public int findLHS(int[] arr) {
        int ans=0;
    HashMap<Integer,Integer> mp=new HashMap<>();
    for(int i:arr){
        mp.put(i, mp.getOrDefault(i, 0)+1);
        if(mp.containsKey(i-1)){
            int value=mp.get(i-1);
            ans=Math.max(ans, value+mp.get(i));
        }
        if(mp.containsKey(i+1)){
            int value=mp.get(i+1);
            ans=Math.max(ans, value+mp.get(i));
        }
    }
    return ans;
    }
}