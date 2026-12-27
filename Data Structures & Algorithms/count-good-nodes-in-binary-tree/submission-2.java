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
    int count = 0;
    public int goodNodes(TreeNode root) {
        countNodes(root, root.val);
        return count;
    }

    private void countNodes(TreeNode node, int maxValue) {
        if (node.val >= maxValue) {
            count++;
            maxValue = node.val;
        }

        if (node.left != null) countNodes(node.left, maxValue);
        if (node.right != null) countNodes(node.right, maxValue);
    }
}
