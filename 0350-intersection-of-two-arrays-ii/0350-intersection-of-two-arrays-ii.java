class Solution {
    public int[] intersect(int[] arr1, int[] arr2) {
         HashMap<Integer,Integer> mp=new HashMap<>();
  List<Integer> li=new ArrayList<>();
  for(int i:arr1)
  mp.put(i, mp.getOrDefault(i, 0)+1);
  for(int i:arr2){
    if(mp.containsKey(i) && mp.get(i)>0){
      li.add(i);
      mp.put(i, mp.get(i)-1);
    }
  }
  int arr[]=new int[li.size()];
  for(int i=0;i<li.size();i++)
  arr[i]=li.get(i);
  return arr;

    }
}