public class OptimizedXtoPowerN {
    public static void main(String[] args) {
        int a = 2;
        int b = 10;
        System.out.println(Optimizedpower(a, b));
    }
    public static int Optimizedpower(int a, int n) {
        if(n == 0) {
            return 1;
        }
        int halfpower = Optimizedpower(a, n/2);
        int halfpowerSq = halfpower * halfpower;

        if(n % 2 != 0) {
            halfpowerSq = a * halfpowerSq;
        }
        return halfpowerSq;
    }
}
