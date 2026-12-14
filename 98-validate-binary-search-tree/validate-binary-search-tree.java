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
    public boolean isValidBST(TreeNode root) {
       TreeNode curr = root;
TreeNode pre;
long prevValue = Long.MIN_VALUE;

while (curr != null) {
    if (curr.left == null) {
        if (curr.val <= prevValue) {
            return false;
        }
        prevValue = curr.val;
        curr = curr.right;
    } else {
        pre = curr.left;

        while (pre.right != null && pre.right != curr) {
            pre = pre.right;
        }

        if (pre.right == null) {
            pre.right = curr;
            curr = curr.left;
        } else {
            pre.right = null;

            if (curr.val <= prevValue) {
                return false;
            }

            prevValue = curr.val;
            curr = curr.right;
        }
    }
}

return true;

    }
}