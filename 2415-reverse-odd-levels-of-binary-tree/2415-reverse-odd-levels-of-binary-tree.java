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
    public TreeNode reverseOddLevels(TreeNode root) {
        if(root==null) return null;
        Queue<TreeNode> q = new LinkedList<>();
        int level = 0;
        q.offer(root);

        while(!q.isEmpty()){
            int s = q.size();
            List<TreeNode> list = new ArrayList<>();
            while(s-- != 0){
                TreeNode temp = q.poll();
                list.add(temp);
                if(temp.left != null) q.offer(temp.left);
                if(temp.right != null) q.offer(temp.right);
            }
            int i =0;
            int j = list.size()-1;
            if(level % 2 != 0){
                while(i<j){
                    swap(list.get(i), list.get(j));
                    i++;
                    j--;
                }
            }
            level++;
        }
        return root;
    }

    public void swap(TreeNode a, TreeNode b){
        int temp = a.val;
        a.val = b.val;
        b.val = temp;
    }
}