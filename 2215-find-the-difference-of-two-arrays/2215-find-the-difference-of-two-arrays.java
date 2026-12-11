class Solution {
    public List<List<Integer>> findDifference(int[] arr1, int[] arr2) {
         int idx1=0,idx2=0;
        HashSet<Integer> hs1=new HashSet<>();
        HashSet<Integer> hs2=new HashSet<>();
        while(idx1<arr1.length && idx2<arr2.length){
            hs1.add(arr1[idx1++]);
            hs2.add(arr2[idx2++]);
        }
        while(idx1!=arr1.length){
             hs1.add(arr1[idx1++]);
        }
        while(idx2!=arr2.length){
            hs2.add(arr2[idx2++]);
        }
        List<Integer> l1=new ArrayList<>();
        List<Integer> l2=new ArrayList<>();
        for(int i:hs1){
            if(!hs2.contains(i))
            l1.add(i);
        }
        for(int i:hs2){
            if(!hs1.contains(i)){
                l2.add(i);
            }
        }
        List<List<Integer>> ans=new ArrayList<>();
        ans.add(l1);
        ans.add(l2);
        return ans;
    }
}