class Solution {

    int count = 0;
    int ans = 0;

    public void Helper(TreeNode root, int k) {

        if (root == null)
            return;

        Helper(root.left, k);

        count++;

        if (count == k) {
            ans = root.val;
            return;
        }

        Helper(root.right, k);
    }

    public int kthSmallest(TreeNode root, int k) {

        Helper(root, k);

        return ans;
    }
}