package Trees;

class TreeNode3 {
    int val;
    TreeNode3 left;
    TreeNode3 right;

    TreeNode3(int val) {
        this.val = val;
    }
}

public class HouseRobberIII {

    public int rob(TreeNode3 root) {
        int ans[] = robHouse(root);
        return Math.max(ans[0], ans[1]);
    }

    public int[] robHouse(TreeNode3 root) {
        if (root == null) {
            return new int[2];
        }

        int left[] = robHouse(root.left);
        int right[] = robHouse(root.right);

        int ans[] = new int[2];

        ans[0] = Math.max(left[0], left[1])
                + Math.max(right[0], right[1]);

        ans[1] = root.val + left[0] + right[0];

        return ans;
    }

    public static void main(String[] args) {
        TreeNode3 root = new TreeNode3(3);
        root.left = new TreeNode3(2);
        root.right = new TreeNode3(3);

        root.left.right = new TreeNode3(3);
        root.right.right = new TreeNode3(1);

        HouseRobberIII obj = new HouseRobberIII();

        System.out.println("Maximum Money: " + obj.rob(root));
    }

}
