package Arrays;

import java.util.*;

public class CountingBits {

    public static int[] countBits(int n) {
        int[] ans = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int j = i;
            while (j != 0) {
                j &= (j - 1);
                ans[i]++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println(Arrays.toString(countBits(n)));
    }

}
