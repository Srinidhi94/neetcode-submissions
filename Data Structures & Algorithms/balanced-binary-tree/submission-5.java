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
    public boolean isBalanced(TreeNode root) {
        return checkHeight(root) != -1;   
    }

    private int checkHeight(TreeNode node) {
        if (node == null) return 0;

        int leftLength = checkHeight(node.left);
        if (leftLength == -1) return -1;

        int rightLength = checkHeight(node.right);
        if (rightLength == -1) return -1;

        if (Math.abs(leftLength - rightLength) > 1) return -1;

        return 1 + Math.max(leftLength, rightLength);
    }
}
