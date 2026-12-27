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
    private int count = 0;
    public int goodNodes(TreeNode root) {
        count(root, Integer.MIN_VALUE);
        return count;
    }

    private void count(TreeNode node, int maxValue) {
        if (node.val >= maxValue) {
            count++;
            maxValue = node.val;
        }

        if (node.left != null) count(node.left, maxValue);
        if (node.right != null) count(node.right, maxValue);
    }
}
