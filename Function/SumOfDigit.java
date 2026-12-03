//IMPORT SCANNER FOR USER INPUT
import java.util.Scanner;

// DEFINE CLASS
public class SumOfDigit {
    // MAIN FUNCTION
    public static void main(String[] args) {
        
        // TAKING NUMBER INPUT FROM THE USER
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        // CALLING FUNCTION AND STORING RESULT
        int result = Sum(num);
        System.out.println("Sum Of all the digits is: "+result);
        sc.close();

    }
    // FUNCTION TO CALCULATE SUM OF DIGIT
    public static int Sum(int n) {
        int sum = 0;
        while(n>0) {
            int r = n % 10; // r for remainder
            sum += r;
            n = n / 10;
        }
        return sum;
    }

}
