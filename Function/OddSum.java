import java.util.Scanner;

public class OddSum {
    public static void main(String[] args) {

        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.print("Sum of all the odd number is: "+sum(num));
        sc.close();

    }

    public static int sum(int n) {
        int sum = 0;
        int i = 1;
        while(i <= n) {
            sum += i;
            i += 2;
        }
        return sum;
    }
}
