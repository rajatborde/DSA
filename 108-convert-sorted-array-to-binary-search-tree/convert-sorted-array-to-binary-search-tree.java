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
    public TreeNode sortedArrayToBST(int[] nums) {
        int l=0;
        int r=nums.length-1;
        return helper(nums, l, r);
    }

    public TreeNode helper(int[] nums, int l, int r){
        if(nums.length==1) return new TreeNode(nums[0], null, null);

        if(l>r) return null;

        int m = ((r+l)/2);
        TreeNode root = new TreeNode();
        root.val=nums[m];
        root.left = helper(nums, l ,m-1);
        root.right = helper(nums, m+1, r);
        return root;
    }
}