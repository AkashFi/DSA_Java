import java.util.*; // or java.uitl.Array

public class InbuildSort {

    public static void display(int num[]) {
        for(int i=0; i<num.length; i++) {
            System.out.print(num[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        // Arrays.sort(arr);
        // display(arr);
        // System.out.println();
        // This is for limit range sorting 
        Arrays.sort(arr, 0, 3);
        display(arr);
    }
}
