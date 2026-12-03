public class Fibonacci {
    public static void main(String[] args) {
        int n = 10;
        System.out.println(fibo(n));
    }
    public static int fibo(int n) {
        if(n == 0  || n == 1) {
            return n;
        }
        int fibNM1 = fibo(n-1);
        int fibNM2 = fibo(n-2);
        int fibN = fibNM1+fibNM2;
        return fibN;
    }
}

