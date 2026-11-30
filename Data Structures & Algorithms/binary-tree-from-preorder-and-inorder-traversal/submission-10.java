class Solution {

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Stack<TreeNode> stack = new Stack<>();

        int preIndex = 0;
        int inIndex = 0;

        TreeNode root = new TreeNode(preorder[preIndex++]);
        stack.push(root);

        while (preIndex < preorder.length) {
            TreeNode current = stack.peek();
            if (current.val != inorder[inIndex]) {
                TreeNode left = new TreeNode(preorder[preIndex++]);
                current.left = left;
                stack.push(left);
            } else {
                TreeNode parent = null;
                while (!stack.isEmpty() && stack.peek().val == inorder[inIndex]) {
                    parent = stack.pop();
                    inIndex++;
                }
                if (parent != null) {
                    TreeNode right = new TreeNode(preorder[preIndex++]);
                    parent.right = right;
                    stack.push(right);
                }
            }
        }

        return root;
    }
}
