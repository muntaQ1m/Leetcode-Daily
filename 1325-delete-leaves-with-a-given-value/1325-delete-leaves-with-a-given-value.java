class Solution {
    public TreeNode removeLeafNodes(TreeNode root, int target) {

        if (root == null)
            return null;

        boolean deleted;

        do {
            deleted = false;

            Queue<TreeNode> queue = new LinkedList<>();
            queue.offer(root);

            while (!queue.isEmpty()) {

                TreeNode node = queue.poll();

                if (node.left != null) {
                    if (node.left.left == null &&
                        node.left.right == null &&
                        node.left.val == target) {

                        node.left = null;
                        deleted = true;
                    } else {
                        queue.offer(node.left);
                    }
                }

                if (node.right != null) {
                    if (node.right.left == null &&
                        node.right.right == null &&
                        node.right.val == target) {

                        node.right = null;
                        deleted = true;
                    } else {
                        queue.offer(node.right);
                    }
                }
            }

            // Root itself can also be a target leaf
            if (root.left == null && root.right == null &&
                root.val == target) {
                return null;
            }

        } while (deleted);

        return root;
    }
}