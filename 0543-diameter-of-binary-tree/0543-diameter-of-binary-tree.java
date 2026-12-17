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
    int diameter = 0; //to store height at everynode;
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return diameter;
        
    }

    public int height(TreeNode root){
        if(root==null) return 0;
        int left = height(root.left);
        int right = height(root.right);

        diameter = Math.max(diameter, left+right);
       
        return 1+ Math.max(left, right);//har level ppe max height ,,, incase subtrees have more height than root
    }
}
/*
left+right);
Because the longest path passing through the current node is:
- Left subtree height + Right subtree height.
- This counts edges, which is exactly what diameter requires.

*/