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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null){
            return null;
        }
        //finding the node in the left subtree
        if(key<root.val){
            root.left=deleteNode(root.left,key);

        }
        //finding the val in the right subtree
        else if(key>root.val){
            root.right=deleteNode(root.right,key);
        }
        //after finding the value check these 3 condns:
        else{
            //CASE1: no left child
            if(root.left==null){
                return root.right;
            }
            //CASE 2: no right child
            else if(root.right==null){
                return root.left;
            }
            //CASE 3: has both children found the kmin val from there
            else{
                TreeNode min=root.right;
                while(min.left!=null){
                    min=min.left;
                }
                root.val=min.val;
                root.right=deleteNode(root.right,min.val);
            }
        }
        return root;
    }
}