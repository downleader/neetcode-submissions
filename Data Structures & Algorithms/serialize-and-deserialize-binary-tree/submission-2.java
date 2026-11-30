public class Codec {

    public String serialize(TreeNode root) {
        StringBuilder result = new StringBuilder();
        dfs(root, result);
        return result.toString();
    }

    private void dfs(TreeNode node, StringBuilder result) {
        if (node == null) {
            return;
        }

        if (result.length() != 0) {
            result.append(",");
        }
        result.append(node.val);

        if (node.left != null) {
            dfs(node.left, result);
        } else {
            if (result.length() != 0) {
                result.append(",");
            }
            result.append("N");
        }

        if (node.right != null) {
            dfs(node.right, result);
        } else {
            if (result.length() != 0) {
                result.append(",");
            }
            result.append("N");
        }
    }

    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }

        String[] preorder = data.split(",");
        if (preorder.length == 0) {
            return null;
        }

        int[] index = new int[1];
        return build(preorder, index);
    }

    private TreeNode build(String[] preorder, int[] index) {
        if (preorder == null || preorder.length == 0) {
            return null;
        }
        if (index[0] == preorder.length) {
            return null;
        }
        if (preorder[index[0]].equals("N")) {
            index[0]++;
            return null;
        }

        TreeNode root = new TreeNode(Integer.valueOf(preorder[index[0]++]));
        root.left = build(preorder, index);
        root.right = build(preorder, index);

        return root;
    }
}
