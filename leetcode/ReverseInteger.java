package leetcode;

public class ReverseInteger {
    public int reverse(int x) {
        boolean isNegative = x<0;
        x = Math.abs(x);
        int reversed = 0;
        while(x>0) {
            if (reversed > Integer.MAX_VALUE / 10) return 0;
            reversed = (reversed*10) + (x%10);
            x = x/10;
        }
        return isNegative ? reversed * -1 : reversed;
    }
}