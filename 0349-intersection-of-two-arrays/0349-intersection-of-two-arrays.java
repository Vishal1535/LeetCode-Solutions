class Solution {
    public int[] intersection(int[] arr1, int[] arr2) {
          HashSet<Integer> hs1 = new HashSet<>();
    HashSet<Integer> hs2 = new HashSet<>();
    for (int i : arr1)
      hs1.add(i);
    for (int i : arr2) {
      if (hs1.contains(i))
        hs2.add(i);
    }
    int ans[] = new int[hs2.size()];
    int idx = 0;
    for (int i : hs2) {
      // System.out.println(i);
      ans[idx++] = i;
    }
    return ans;
    }
}