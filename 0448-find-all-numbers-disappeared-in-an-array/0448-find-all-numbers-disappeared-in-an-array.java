class Solution {
    public List<Integer> findDisappearedNumbers(int[] arr) {
        HashSet<Integer> hs = new HashSet<>();
        int count = 1;
        List<Integer> li = new ArrayList<>();
        for (int i : arr)
            hs.add(i);
        for (int i : arr) {
            if (!hs.contains(count))
                li.add(count);
            count++;
        }
        return li;
    }
}