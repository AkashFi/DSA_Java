public class BinomialCoeffnCr {

    public static int fact(int n) {
        int f=1;
        for(int i=1; i<=n; i++) {
            f=f*i;
        }
        return f;
    }
    public static int BinomilaCoeff(int n, int r){
        int coeff = fact(n)/(fact(r)*fact(n-r));
        return coeff;
    }
    public static void main(String[] args) {
        
        int BinoCoeff = BinomilaCoeff(5, 3);
        System.out.println(BinoCoeff);
    }
}
