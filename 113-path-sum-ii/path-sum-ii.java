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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        dfs(root,targetSum,0,ans,new ArrayList<>());
        return ans;
            }

            public void dfs(TreeNode root,int targetSum,int currentSum,List<List<Integer>> ans,List<Integer> sub){
                if(root==null){
                    return;
                }
                currentSum+=root.val;
                sub.add(root.val);
                if(root.left==null && root.right==null && targetSum==currentSum){
                        ans.add(new ArrayList<>(sub));
                }
                dfs(root.left,targetSum,currentSum,ans,sub);
                dfs(root.right,targetSum,currentSum,ans,sub);
                sub.remove(sub.size()-1);
            }
}