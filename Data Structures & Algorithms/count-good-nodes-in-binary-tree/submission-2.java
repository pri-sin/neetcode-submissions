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

/*class Solution {
    int count=0;
    public int goodNodes(TreeNode root) {
        if (root==null) return 0;
        int max=root.val;
        getNodes(root, max);
        return count;
    }

    public void getNodes(TreeNode root, int max){
        if(root==null) return;

        if(root.val>=max){
            count++;
            max=root.val;
        }

        getNodes(root.left, max);
        getNodes(root.right, max);
    }
}*/

class Solution {
    int global=0;
    public int goodNodes(TreeNode root) {
        getResult(root, root.val);
        return global;
    }

    public void getResult(TreeNode root, int count){
        if(root==null) return;

        if(root.val>=count){
            global++;
            count=root.val;
        }

        getResult(root.left, count);
        getResult(root.right, count);
    }
}
