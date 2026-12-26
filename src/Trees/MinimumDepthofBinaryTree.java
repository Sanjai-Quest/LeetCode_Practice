package Trees;


import java.util.LinkedList;
import java.util.Queue;

class TreeNode4 {
    int val;
    TreeNode4 left;
    TreeNode4 right;

    TreeNode4(int val) {
        this.val = val;
    }
}

public class MinimumDepthofBinaryTree {

    public static int minDepth(TreeNode4 root) {
        if (root == null) return 0;

        Queue<TreeNode4> queue = new LinkedList<>();
        queue.offer(root);

        int minLevel = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();

            for (int i = 0; i < size; i++) {
                TreeNode4 node = queue.poll();

                if (node.left == null && node.right == null)
                    return minLevel;

                if (node.left != null)
                    queue.offer(node.left);

                if (node.right != null)
                    queue.offer(node.right);
            }

            minLevel++;
        }

        return minLevel;
    }

    public static void main(String[] args) {

        TreeNode4 root = new TreeNode4(3);
        root.left = new TreeNode4(9);
        root.right = new TreeNode4(20);

        root.right.left = new TreeNode4(15);
        root.right.right = new TreeNode4(7);

        System.out.println(minDepth(root));
    }

}
