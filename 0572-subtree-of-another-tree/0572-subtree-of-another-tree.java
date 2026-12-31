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
    
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        Queue<TreeNode> q = new LinkedList<>();
        List<TreeNode> list = new LinkedList<>();
        if(root==null && subRoot ==null) return true;
        if(root==null|| subRoot==null) return false;
        q.add(root);
        while(!q.isEmpty()){
            TreeNode temp = q.poll();
            if(temp.left!=null) q.add(temp.left);
            if(temp.right!=null) q.add(temp.right);
            if(temp.val==subRoot.val) list.add(temp);
        }
        for(int i=0;i<list.size();i++){
            boolean a=same(list.get(i),subRoot);
            if(a==true) return true;
        }
        return false;
    }
    public boolean same(TreeNode node1,TreeNode node2){
        if(node1==null&&node2==null) return true;
        if(node1 == null || node2 == null) return false;
        if(node1.val!=node2.val) return false;
        boolean a = same(node1.left,node2.left);
        boolean b = same(node1.right,node2.right);
        return a&&b;
    }
}