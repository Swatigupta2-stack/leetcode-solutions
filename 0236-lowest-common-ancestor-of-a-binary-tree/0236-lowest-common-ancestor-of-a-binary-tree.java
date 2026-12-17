/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
      if(root ==null || root == p|| root == q){
        return root;
      }
      
       TreeNode left = lowestCommonAncestor(root.left, p, q);
       TreeNode right = lowestCommonAncestor(root.right, p, q);

       if(left !=null && right != null){
        return root;
      }

       if(left != null){//not null means it encountered either p or q ,,p ya q mil jayega to wo further checking nhi karega usi p ya q pe rahega
        return left;
        } //return THAT p or q node

        return right; //Agar left ko kuchh nhi mila to wo null pe chala jayega ...to is case me right return hoga either p or q ke saath ya fir as null!!
       }
    
}