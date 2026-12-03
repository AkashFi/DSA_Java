public class BubbleSort {

    public static void bubblesort(int arr[]) {
        for(int turn=0; turn<arr.length-1; turn++) { // we can also take turn<=n.length-2
            for(int j=0; j<arr.length-1-turn; j++) { // turn<=n-2-turn
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    public static void display(int arr[]) {
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        bubblesort(arr);
        display(arr);
    }
}
