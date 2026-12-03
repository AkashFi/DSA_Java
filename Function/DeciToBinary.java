public class DeciToBinary {

    public static int BinaryNum(int n) {
        int bin = 0;
        int pow = 0;
        while(n>0) {
            int r = n % 2;
            bin = bin + (r *(int)Math.pow(10,pow));
            n = n / 2;
            pow++;
        }
        return bin;
    }
    public static void main(String[] args) {
        System.out.println(BinaryNum(7));
    }
}
