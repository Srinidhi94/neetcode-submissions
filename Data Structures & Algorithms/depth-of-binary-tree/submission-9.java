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
    public int maxDepth(TreeNode root) {
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair<>(root, 1));
        int maxDepth = 0;

        while (!queue.isEmpty()) {
            Pair<TreeNode, Integer> pair = queue.poll();
            TreeNode node = pair.node;
            Integer depth = pair.depth;

            if (node != null) {
                maxDepth = Math.max(maxDepth, depth);
                queue.add(new Pair<>(node.left, depth + 1));
                queue.add(new Pair<>(node.right, depth + 1));
            }
        }

        return maxDepth;
    }
}

class Pair<K, V> {
    K node;
    V depth;

    Pair(K node, V depth) {
        this.node = node;
        this.depth = depth;
    }
}
