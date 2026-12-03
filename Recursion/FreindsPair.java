public class FreindsPair {
    public static void main(String[] args) {
        int n = 3;
        System.out.println(freindspair(n));
    }
    public static int freindspair(int n) {
        // single choices
        if(n == 1 || n == 2) {
            return n;
        }
        // pair
        int fnm1 = freindspair(n-1);

        int fnm2 = freindspair(n-2);
        int pairways = (n-1)*fnm2;

        //total ways
        int totlways = fnm1 + pairways;
        return totlways;
    }
}
