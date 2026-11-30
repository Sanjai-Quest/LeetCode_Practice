package Arrays;

public class BestTimeToBuySellStock {

    public static int maxProfit(int[] prices) {
        int best = 0;
        int low = Integer.MAX_VALUE;

        for(int p : prices) {
            if(p < low) low = p;
            else if(p - low > best) best = p - low;
        }
        return best;
    }

    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));
    }
}
