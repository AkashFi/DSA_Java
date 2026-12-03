public class OccuranceElement {
    public static void main(String[] args) {
        
        int arr[] = {8,3,2,1,5,6,7,5};
        System.out.println(firstOccurance(arr, 5, 0));
    }
    public static int firstOccurance(int arr[], int key, int i) {
        if(i == arr.length-1) {
            return -1;
        }
        if(arr[i] == key) {
            return i;
        }
        return firstOccurance(arr, key, i+1);
    }
}
