// IMPORT SCANNER FOR USER INPUT
import java.util.Scanner;

// DEFINE CLASS
public class Factorial {

    // MAIN FUNCTION
    public static void main(String[] args) {

    // TAKING NUMBER INPUT FROM THE USER
    Scanner sc  = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = sc.nextInt();
    
    // CALLING FUNCTION AND PRINT RESULT
    System.out.print("Factorial of "+ num +" is: " +fact(num));
    sc.close();
    
   }

   // FUNCTION TO CALCULATE FACTORIAL OF A NUMBER
   public static int fact(int n)  {
    int fact = 1;
    int i = 1;
    
    while(i <= n) {
        fact = fact *i;
        i++;
    }
    return fact;
   }
}
