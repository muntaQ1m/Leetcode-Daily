public class Codec {

    // Serialize: Convert tree into a string
    public String serialize(TreeNode root) {

        if (root == null) {
            return "#";
        }

        return root.val + "," +
               serialize(root.left) + "," +
               serialize(root.right);
    }

    // Deserialize: Convert string back into a tree
    public TreeNode deserialize(String data) {

        String[] tokens = data.split(",", -1);
        int[] index = {0};

        return build(tokens, index);
    }

    private TreeNode build(String[] tokens, int[] index) {

        String tok = tokens[index[0]++];

        if (tok.equals("#")) {
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(tok));

        node.left = build(tokens, index);
        node.right = build(tokens, index);

        return node;
    }
}
