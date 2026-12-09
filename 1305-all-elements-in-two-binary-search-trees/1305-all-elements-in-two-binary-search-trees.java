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
// class Solution {
//     public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
//         List<Integer> result = new ArrayList<>();
        
//         // Collect all elements from both trees using BFS
//         collectElements(root1, result);
//         collectElements(root2, result);
        
//         // Sort the combined list in ascending order
//         Collections.sort(result);
        
//         return result;
//     }
    
//     private void collectElements(TreeNode root, List<Integer> result) {
//         if (root == null) return;
        
//         Queue<TreeNode> queue = new LinkedList<>();
//         queue.offer(root);
        
//         while (!queue.isEmpty()) {
//             TreeNode node = queue.poll();
//             result.add(node.val);
            
//             if (node.left != null) queue.offer(node.left);
//             if (node.right != null) queue.offer(node.right);
//         }
//     }
// }


class Solution {
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        
        // Inorder traversal gives sorted lists automatically
        inorder(root1, list1);
        inorder(root2, list2);
        
        // Merge the two sorted lists
        return mergeSortedLists(list1, list2);
    }
    
    private void inorder(TreeNode node, List<Integer> list) {
        if (node == null) return;
        inorder(node.left, list);
        list.add(node.val);
        inorder(node.right, list);
    }
    
    private List<Integer> mergeSortedLists(List<Integer> l1, List<Integer> l2) {
        List<Integer> merged = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < l1.size() && j < l2.size()) {
            if (l1.get(i) <= l2.get(j)) {
                merged.add(l1.get(i++));
            } else {
                merged.add(l2.get(j++));
            }
        }
        
        // Add any remaining elements
        while (i < l1.size()) merged.add(l1.get(i++));
        while (j < l2.size()) merged.add(l2.get(j++));
        
        return merged;
    }
}