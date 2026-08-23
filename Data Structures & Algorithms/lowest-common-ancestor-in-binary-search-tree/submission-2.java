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
    public TreeNode lowestCommonAncestor(TreeNode node, TreeNode p, TreeNode q) {

        if(node == null || p == null || q == null) {
            return null;
        }

        if (Math.max(p.val, q.val) < node.val) {
            return lowestCommonAncestor(node.left, p, q);
        } else if (Math.min(p.val, q.val) > node.val) {
            return lowestCommonAncestor(node.right, p, q);
        } else {
            return node;
        }
        
    }
}
