
class Solution {

    public static TreeNode Helper(
            int preorder[], int prelow, int prehigh,
            int inorder[], int inlow, int inhigh) {

        if (prelow > prehigh || inlow > inhigh)
            return null;

        TreeNode root = new TreeNode(preorder[prelow]);

        int i = inlow;

        while (inorder[i] != preorder[prelow]) {
            i++;
        }

        int left = i - inlow;

        root.left = Helper(
                preorder,
                prelow + 1,
                prelow + left,
                inorder,
                inlow,
                i - 1);

        root.right = Helper(
                preorder,
                prelow + left + 1,
                prehigh,
                inorder,
                i + 1,
                inhigh);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        return Helper(
                preorder, 0, preorder.length - 1,
                inorder, 0, inorder.length - 1);
    }
}
