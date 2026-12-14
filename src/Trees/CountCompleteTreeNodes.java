package Trees;

public class CountCompleteTreeNodes {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = leftDepth(root);
        int right = rightDepth(root);

        if (right == left) {
            return (1 << left) - 1;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private int leftDepth(TreeNode node) {
        int depth = 0;

        while (node != null) {
            node = node.left;
            depth++;
        }

        return depth;
    }

    private int rightDepth(TreeNode node) {
        int depth = 0;

        while (node != null) {
            node = node.right;
            depth++;
        }

        return depth;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);

        CountCompleteTreeNodes obj = new CountCompleteTreeNodes();

        System.out.println("Total Nodes: " + obj.countNodes(root));
    }
}