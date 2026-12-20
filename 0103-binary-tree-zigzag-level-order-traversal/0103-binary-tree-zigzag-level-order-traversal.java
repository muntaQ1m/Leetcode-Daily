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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();

        if (root == null)
            return ans;
        
        Queue <TreeNode> queue = new LinkedList<>();
        queue.add (root);

        boolean left2right = true;

        while (!queue.isEmpty()) {
            int size = queue.size();
            LinkedList <Integer> level = new LinkedList<>();

            for (int i=0; i<size; i++) {
                TreeNode current = queue.poll();

                if (left2right)
                    level.addLast(current.val);
                else 
                    level.addFirst (current.val);

                if (current.left != null)
                    queue.add (current.left);
                if (current.right != null)
                    queue.add (current.right);
            }
            ans.add (level);
            left2right = !left2right;
        }
        return ans;
    }
}