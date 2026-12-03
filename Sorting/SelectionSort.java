public class SelectionSort {

    public static void selectionSort(int num[]) {
        for(int i=0; i<num.length-1; i++) { // or i=0; i<=num.length-2;
            int minPos = i;
            for(int j=i+1; j<num.length; j++) { // or j=i+1; j<=num.length-1;
                if(num[minPos] > num[j]) {
                    minPos = j;
                }
            }
            //swap
            int temp = num[minPos];
            num[minPos] = num[i];
            num[i] = temp;
        }
    }
    public static void display(int num[]) {
        for(int i=0; i<num.length; i++) {
            System.out.print(num[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        selectionSort(arr);
        display(arr);
    }
}
