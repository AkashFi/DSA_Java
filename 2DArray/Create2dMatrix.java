import java.util.Scanner;

public class Create2dMatrix {
    public static void main(String[] args) {
        
        int Matrix[][] = new int[3][3];

        Scanner sc = new Scanner(System.in);
        for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                System.out.print("Enter Matrix["+i+","+j+"]: ");
                Matrix[i][j] = sc.nextInt();
            }
        }
         for(int i=0; i<3; i++) {
            for(int j=0; j<3; j++) {
                System.out.print(Matrix[i][j]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
