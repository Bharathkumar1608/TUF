/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int data) { data = data; left = null, right = null }
 * }
 **/

class Solution {
    public int maxDepth(TreeNode root) {
        return rec(root);
    }
    static int rec(TreeNode root){
        if(root==null){
            return 0;
        }
        int l=rec(root.left);
        int r=rec(root.right);

        return 1+Math.max(l,r);
    }
}