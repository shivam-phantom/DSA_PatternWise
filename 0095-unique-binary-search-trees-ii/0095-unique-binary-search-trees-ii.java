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
    public List<TreeNode> generateTrees(int n) {
        return solve(1,n);
    }

    public List<TreeNode> solve(int start,int end){
        List<TreeNode> res = new ArrayList<>();
        if(start>end){
            res.add(null);
            return res;
        }
        for(int root = start;root<=end;root++){
            List<TreeNode> leftTrees = solve(start,root-1);
            List<TreeNode> rightTrees = solve(root+1,end);

            for(TreeNode left : leftTrees){
                for(TreeNode right : rightTrees){
                    TreeNode newNode = new TreeNode(root);
                    newNode.left=left;
                    newNode.right=right;
                    res.add(newNode);
                }
            }

        }
        return res;
    }
}