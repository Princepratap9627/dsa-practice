class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

public class SearchBST {

    static TreeNode searchBST(TreeNode root, int val) {

        if (root == null)
            return null;

        if (root.val == val)
            return root;

        if (val < root.val)
            return searchBST(root.left, val);
        else
            return searchBST(root.right, val);
    }

    static void printTree(TreeNode root) {
        if (root == null)
            return;

        System.out.print(root.val + " ");
        printTree(root.left);
        printTree(root.right);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        int val = 2;

        TreeNode result = searchBST(root, val);

        if (result != null) {
            System.out.print("Subtree: ");
            printTree(result);
        } else {
            System.out.println("Value not found");
        }
    }
}