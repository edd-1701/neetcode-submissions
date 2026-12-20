class Solution {
    private Map<Integer, Integer> inorderMap = new HashMap<>();
    private int[] preorder;
    private int preorderIdx = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;

        for (var i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return createNode(0, preorder.length - 1);
    }

    private TreeNode createNode(final int left, final int right) {
        if (left > right) {
            return null;
        }

        final var node = new TreeNode(preorder[preorderIdx++]);

        final var inorderIdx = inorderMap.get(node.val);
        node.left = createNode(left, inorderIdx - 1);
        node.right = createNode(inorderIdx + 1, right);

        return node;
    }
}
