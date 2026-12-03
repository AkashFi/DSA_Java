public class TillingProblem {
    public static void main(String[] args) {
        int n = 4;
        System.out.println(tillinproblem(n));
    }
    public static int tillinproblem(int n) { // 2*n floor size
        // base case
        if(n == 0 || n == 1) {
            return 1;
        }
        // kaam
        // verticle choice
        int fnm1 = tillinproblem(n-1);

        //horizontal choice
        int fnm2 = tillinproblem(n-2);

        int totalways = fnm1+fnm2;
        return totalways;
    }
}
