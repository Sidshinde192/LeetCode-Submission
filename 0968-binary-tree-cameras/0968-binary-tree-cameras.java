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

    private int cameraCount =0;

    private int needCamera = 0;
    private int hasCamera = 1;
    private int covered = 2;
    private int noNeed = 3;
    public int minCameraCover(TreeNode root) {

        cameraCount = getCameraStatusForEachNode(root) == needCamera ? cameraCount + 1 : cameraCount;
        

        return cameraCount;
        
    }

    public int getCameraStatusForEachNode(TreeNode root){
        if(root == null){
            return noNeed;
        }

        if(root.left == null && root.right == null){
            return needCamera;
        }

        int leftStatus = getCameraStatusForEachNode(root.left);
        int rightStatus = getCameraStatusForEachNode(root.right);

        if(leftStatus == needCamera || rightStatus == needCamera){
            cameraCount++;
            return hasCamera;
        }

        if(leftStatus == hasCamera || rightStatus == hasCamera){
            return covered;
        }

        return needCamera;
    }
}