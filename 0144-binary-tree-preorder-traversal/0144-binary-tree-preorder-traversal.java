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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> list = new LinkedList<>();
        pre(root,list);
        return list;
    }
    public void pre(TreeNode node,List<Integer> list){
        if(node==null) return;
        list.add(node.val);
        if(node.left!=null) pre(node.left,list);
        if(node.right!=null) pre(node.right,list);
        return;
    }
}