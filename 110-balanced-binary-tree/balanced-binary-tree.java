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
    public boolean isBalanced(TreeNode root) {
        return hieght(root)!=-1;
    }
    public int hieght(TreeNode root){
        if(root==null)return 0;
        int left=hieght(root.left);
        int right=hieght(root.right);
        if(left==-1){
            return -1;
        }
        if(right==-1)return -1;
        int ans=Math.abs(right-left);
        if(ans>1){
            return -1;
        }
        return Math.max(left,right)+1;
        }
}