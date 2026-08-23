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
    int result = 0;
    public int diameterOfBinaryTree(TreeNode node) {
        diameter(node);
        return result;
    }

    public int diameter(TreeNode node) {
        if(node == null) {
            return 0;
        }

        int lh = diameter(node.left);
        int rh = diameter(node.right);

        result = Math.max(result, lh+rh);

        return Math.max(lh, rh)+1;
        
    }
}
