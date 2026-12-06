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
    private int left_d(TreeNode root){
        int depth = 0;
        while(root != null){
            root = root.left;
            depth++;
        }
        return depth;
    }
     public int right_d(TreeNode root){
        int depth = 0;
        while(root != null){
            root = root.right;
            depth++;
        }
        return depth;
     }
    public int countNodes(TreeNode root) {
        if (root == null) {
          return 0;
}
        int left = left_d(root);
        int right = right_d(root);
        if(left == right){
            return  (int) Math.pow(2 , left) - 1;
        }
        return  1 + countNodes(root.left) + countNodes(root.right);

        
    }
}