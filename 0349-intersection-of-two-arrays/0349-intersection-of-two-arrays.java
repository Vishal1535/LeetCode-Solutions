class Solution {
    public int[] intersection(int[] arr1, int[] arr2) {
         HashSet<Integer> hs1 = new HashSet<>();
    List<Integer> li = new ArrayList<>();
    HashSet<Integer> hs2 = new HashSet<>();
    for (int i : arr1)
      hs1.add(i);
    for (int i : arr2) {
      if (hs1.contains(i) && !hs2.contains(i)) {
        hs2.add(i);
        li.add(i);
      }
    }
    int ans[] = new int[li.size()];
    for (int i = 0; i < ans.length; i++) {
      ans[i] = li.get(i);
    }
    return ans;
    }
}