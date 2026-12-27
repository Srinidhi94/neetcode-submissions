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
        if (root == null)
            return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            TreeNode rightSide = null;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (rightSide == null) rightSide = node;

                if (node != null) {
                    queue.add(node.right);
                    queue.add(node.left);
                }
            }

            if (rightSide != null)
                result.add(rightSide.val);
        }

        return result;
    }
}
