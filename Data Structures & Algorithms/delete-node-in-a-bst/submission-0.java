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
    public TreeNode deleteNode(TreeNode node, int key) {

        if(node == null) {
            return null;
        }

        if(node.val > key) {
            node.left = deleteNode(node.left, key);
        } else if(node.val < key) {
            node.right = deleteNode(node.right, key);
        } else {
            if(node.left == null) {
              return node.right;
            } else if(node.right == null) {
              return node.left;
            } else {
              node.val = getInOrderPredecessor(node.right).val;
              node.right = deleteNode(node.right, node.val);
            }
        }
        return node;
    }

    private TreeNode getInOrderSuccessor(TreeNode node) {
        if(node == null) {
            return null;
        }
        TreeNode curr = node;

        while(curr.right !=null) {
            curr = curr.right;
        }
        return curr;
    }

    private TreeNode getInOrderPredecessor(TreeNode node) {
        if(node == null) {
            return null;
        }
        TreeNode curr = node;

        while(curr.left !=null) {
            curr = curr.left;
        }
        return curr;
    }
}