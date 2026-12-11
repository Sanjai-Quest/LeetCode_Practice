package Arrays;

public class LongestContinuousIncreasingSequence {

    public static int findLengthOfLCIS(int[] nums) {
        int maxLen=1;
        int curr=0;
        for (int i = 1; i < nums.length; i++) {
            if(nums[i]>nums[i-1]){
                curr++;
            }
            else{

                curr=0;
            }
            maxLen=Math.max(maxLen,curr+1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 5, 4, 7};
        System.out.println(findLengthOfLCIS(nums));
    }

}
