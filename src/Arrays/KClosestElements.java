package Arrays;

import java.util.ArrayList;
import java.util.List;

public class KClosestElements {

    /*
    Time complexity: O(log(n − k + 1) + k)
    Space complexity: O(k) for the returned list, O(1) auxiliary space.
     */

    static List<Integer> findClosestElement(int[] arr, int k, int x) {
        int left = 0, right = arr.length - k;
        while(left < right) {
            int mid = left + (right - left) / 2;
            if(x - arr[mid + k] < arr[mid] - x) left = mid + 1;
            else right = mid;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = left; i < left + k; i++) {
            res.add(arr[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int k = 4;
        int x = 3;
        System.out.println(findClosestElement(arr, k, x));
    }

}
