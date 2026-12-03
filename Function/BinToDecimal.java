public class BinToDecimal {

    public static int DecimalNum(int n) {
        int dec = 0;
        int pow = 0;
        while(n>0) {
            int r = n % 10;
            dec = dec + (r *(int)Math.pow(2,pow));
            n = n / 10;
            pow++;
        }
        return dec;
    }
    public static void main(String[] args) {
        System.out.println(DecimalNum(101));
    }
}
