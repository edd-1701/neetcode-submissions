class Solution {
    TreeNode p;
    TreeNode q;
    TreeNode lca;

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        this.p = p;
        this.q = q;

        traverse(root);

        return lca;
    }

    private boolean traverse(TreeNode node) {
        if (node == null) {
            return false;
        }

        final var hasLeft = traverse(node.left);
        final var hasRight = traverse(node.right);
        final var isOneOfTargets = node.equals(p) || node.equals(q);

        if (hasLeft && hasRight || isOneOfTargets && hasLeft || isOneOfTargets && hasRight) {
            lca = node;
        }

        return hasLeft || hasRight || isOneOfTargets;
    }
}
