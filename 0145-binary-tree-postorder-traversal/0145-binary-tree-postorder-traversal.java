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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> list = new LinkedList<>();
        post(root,list);
        return list;
    }
    public void post(TreeNode node , List<Integer> list){
        if(node==null) return;
        if(node.left!=null) post(node.left,list);
        if(node.right!=null) post(node.right,list);
        list.add(node.val);
        return; 
    }
}