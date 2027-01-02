package Arrays;

public class SearchinRotatedSortedArray {

    public static int search(int[] nums, int target) {
        int n = nums.length;
        int left = 0, right = n - 1;

        while(left <= right) {
            int mid = left + (right - left) / 2;
            if(nums[mid] == target) return mid;

            if(nums[left] <= nums[mid]) {
                if(target >= nums[left] && target <= nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if(target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2, 4, 5, 0, 6, 7};
        int target = 0;
        System.out.println(search(nums, target));

    }

}
