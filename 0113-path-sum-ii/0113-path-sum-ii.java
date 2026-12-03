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
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        if(root == null){
            return ans;
        }
        int sum =0;

        dfs(ans, temp, root, sum, targetSum);
        return ans;
    }

    public void dfs(List<List<Integer>> ans, List<Integer> temp, TreeNode root, int sum, int targetSum){
        if(root == null){
            return;
        }

        sum += root.val;
        temp.add(root.val);

        if(root.left == null && root.right == null){
            if(sum == targetSum){
                ans.add(new ArrayList<>(temp));
            }
        }
        else{
            dfs(ans, temp, root.left, sum, targetSum);
            dfs(ans, temp, root.right, sum, targetSum);
        }

        temp.remove(temp.size() -1);
    }
}