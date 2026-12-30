package Arrays;

public class PalindromeNumber {

    public static boolean isPalindrome(int x) {
        int rev=0, d= 0, n=0;
        if(x<0)
            return(false);
        n=x;
        while(n!=0) {
            d= n%10;
            n=n/10;
            rev=rev*10+ d;
        }
        if(x==rev) return(true);
        else return(false);
    }

    public static void main(String[] args) {
        int n = 121;
        System.out.println(isPalindrome(n));
    }

}
