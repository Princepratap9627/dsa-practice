class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class LowestCommonAncestorBST {

    static TreeNode lowestCommonAncestor(TreeNode root, int p, int q) {

        if (root == null)
            return null;

        if (p < root.val && q < root.val)
            return lowestCommonAncestor(root.left, p, q);

        if (p > root.val && q > root.val)
            return lowestCommonAncestor(root.right, p, q);

        return root;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        int p = 2;
        int q = 8;

        TreeNode result = lowestCommonAncestor(root, p, q);

        System.out.println("LCA: " + result.val);
    }
}