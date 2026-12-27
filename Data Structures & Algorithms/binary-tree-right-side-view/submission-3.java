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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode rightSideNode = null;
            int size = queue.size();

            while (size-- > 0) {
                TreeNode node = queue.poll();
                if (rightSideNode == null) rightSideNode = node;

                if (node.right != null) queue.add(node.right);
                if (node.left != null) queue.add(node.left);
            }

            if (rightSideNode != null) result.add(rightSideNode.val);
        }

        return result;
    }
}
