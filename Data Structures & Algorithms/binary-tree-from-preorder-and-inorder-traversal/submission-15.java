class Solution {

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || preorder.length == 0) {
            return null;
        }
        if (inorder == null || inorder.length == 0) {
            return null;
        }
        if (preorder.length != inorder.length) {
            return null;
        }

        int preIndex = 0;
        int inIndex = 0;

        TreeNode head = new TreeNode(Integer.MAX_VALUE);
        TreeNode current = head;

        while (current != null && inIndex < inorder.length) {
            if (current.val != inorder[inIndex]) {
                TreeNode left = new TreeNode(preorder[preIndex++]);
                left.right = current;
                if (current.left == null) {
                    current.left = left;
                } else {
                    TreeNode prev = current.left;
                    while (prev.right != null && prev.right != current) {
                        prev = prev.right;
                    }
                    prev.right = left;
                }
                current = left;
            } else {
                TreeNode right = current.right;
                current.right = null;
                current = right;
                inIndex++;
            }
        }

        while (current != null) {
            TreeNode next = current.right;
            current.right = null;
            current = next;
        }

        return head.left;
    }
}
