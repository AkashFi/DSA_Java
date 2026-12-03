public class PairsOfArray {

    public static void pairsOfArray(int num[]) {
        int totalpair = 0;
        for(int i=0; i<num.length; i++) {
            for(int j=i+1; j<num.length; j++) {
                System.out.print("("+num[i]+","+num[j]+")");
                totalpair++;
            }
            System.out.println();
        }
        System.out.println("Total pair is: "+totalpair);
    }
    public static void main(String[] args) {
        int number[] = {2,4,6,8,10};
        pairsOfArray(number);
    }
}
