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
    /* very important, understand tree memoization. every node calculates once
   rob(TreeNode node, boolean parentRobbed) will NOT WORK OPTIMALLY COMPARE BOTH METHODS 
    */ 
     public int rob(TreeNode root) {
        int[] result = robTree(root);
        return Math.max(result[0], result[1]);
    }

    // result[0] = rob this node
    // result[1] = don't rob this node
    private int[] robTree(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }

        int[] left = robTree(node.left);
        int[] right = robTree(node.right);

        int rob = node.val + left[1] + right[1];

        int skip = Math.max(left[0], left[1])
                 + Math.max(right[0], right[1]);

        return new int[]{rob, skip};
    }

     private int rob(TreeNode node, boolean parentRobbed) {
        if (node == null) {
            return 0;
        }

        if (parentRobbed) {
            return rob(node.left, false)
                 + rob(node.right, false);
        }

        int take = node.val
                 + rob(node.left, true)
                 + rob(node.right, true);

        int skip = rob(node.left, false)
                 + rob(node.right, false);

        return Math.max(take, skip);
    }
}