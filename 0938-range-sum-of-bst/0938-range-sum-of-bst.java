/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public static void Helper(TreeNode root, int low, int high, int arr[]) {
        if (root == null)
            return;
        if (root.val >= low && root.val <= high)
            arr[0] += root.val;
        Helper(root.left, low, high, arr);
        Helper(root.right, low, high, arr);
    }

    public int rangeSumBST(TreeNode root, int low, int high) {
        int arr[] = new int[1];
        arr[0] = 0;
        Helper(root, low, high, arr);
        return arr[0];
    }
}