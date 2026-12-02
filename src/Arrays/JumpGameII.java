package Arrays;

public class JumpGameII {

    public static int jump(int[] nums) {
        int ans = 0;
        int end = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; ++i) {
            farthest = Math.max(farthest, i + nums[i]);
            if (farthest >= nums.length - 1) {
                ++ans;
                break;
            }
            if (i == end) {
                ++ans;
                end = farthest;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] dis = {2,3,1,1,4};
        System.out.println(jump(dis));
    }

}
