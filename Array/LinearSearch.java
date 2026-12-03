public class LinearSearch {

    public static int linearSearch(int num[], int key) {
        for(int i=0; i<num.length; i++) {
            if(num[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int number[] = {2,5,10,9,8};
        int key = 9;
        int index = linearSearch(number, key);

        if(index == -1) {
            System.out.println("Not found");
        }
        else {
            System.out.println("Found at index: "+index);
        }
    }
}
