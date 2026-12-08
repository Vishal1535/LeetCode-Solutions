
class Solution {

    public static TreeNode SubRootFind(TreeNode root, TreeNode subRoot) {

        if (root == null)
            return null;

        if (root.val == subRoot.val)
            return root;

        TreeNode left = SubRootFind(root.left, subRoot);

        if (left != null)
            return left;

        return SubRootFind(root.right, subRoot);
    }

    public static boolean Helper(TreeNode root, TreeNode subNode) {

        if (root == null && subNode == null)
            return true;

        if (root == null || subNode == null)
            return false;

        if (root.val != subNode.val)
            return false;

        return Helper(root.left, subNode.left) &&
               Helper(root.right, subNode.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (subRoot == null)
            return true;

        if (root == null)
            return false;

        if (root.val == subRoot.val && Helper(root, subRoot))
            return true;

        return isSubtree(root.left, subRoot) ||
               isSubtree(root.right, subRoot);
    }
}
