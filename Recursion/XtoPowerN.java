public class XtoPowerN {
    public static void main(String[] args) {
        int a = 2;
        int b = 10;
        System.out.println(Power(a, b));
    }
    public static int Power(int x, int n) {
        if(n == 0) {
            return 1;
        }
        int xNM1 = Power(x, n-1);
        int xN = x * xNM1;
        return xN;
    }
}
