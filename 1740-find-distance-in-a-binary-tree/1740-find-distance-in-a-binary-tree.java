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
    public int findDistance(TreeNode root, int p, int q) {
        TreeNode lca = findLCA(root, p, q);
        int dist1 = getDepth(lca, p, 0);
        int dist2 = getDepth(lca, q, 0);

        return dist1 + dist2;
    }

    private TreeNode findLCA(TreeNode root, int p, int q){
        if(root == null || root.val == p || root.val == q){
            return root;
        }

        TreeNode left = findLCA(root.left, p, q);
        TreeNode right = findLCA(root.right, p, q);

        if(left == null){
            return right;
        }
        else if(right == null){
            return left;
        }
        else{
            return root;
        }
    }

    private int getDepth(TreeNode root, int a, int currentDepth){
        if(root == null){
            return 0;
        }

        if(root.val == a){
            return currentDepth;
        }

        int left = getDepth(root.left, a, currentDepth + 1);
        int right = getDepth(root.right, a, currentDepth + 1);

        return Math.max(left, right);
    }
}