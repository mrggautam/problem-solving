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
    public List<List<Integer>> levelOrder(TreeNode root) {

        if(root == null) {
            return new ArrayList();
        }

        List<List<Integer>> result = new ArrayList();

        Queue<TreeNode> queue = new LinkedList();
        queue.add(root);
        queue.add(null);
        
        List<Integer> levelResult = new ArrayList();
        while(!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if(curr != null) {
                if(curr.left != null) {
                    queue.add(curr.left);
                }
                if(curr.right != null) {
                    queue.add(curr.right);
                }
                levelResult.add(curr.val);
            } else {
                result.add(levelResult);
                levelResult = new ArrayList();
                if(!queue.isEmpty()) {
                    queue.add(null);
                }
            }
        }

        return result;
    }
}
