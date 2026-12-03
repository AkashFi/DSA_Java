public class LargestSmallestValue {

    public static int LargestSmallest(int num[]) {
       int largest = Integer.MIN_VALUE; // -infinity
       int Smallest = Integer.MAX_VALUE; // +infinity

       for(int i=0; i<num.length; i++) {
        if(largest < num[i]) {
            largest = num[i];
        }
        if(Smallest > num[i]) {
            Smallest = num[i];
        }
       }
       System.out.println("Smallest value is: "+Smallest);
       return largest;
    }
    public static void main(String[] args) {
        int number[] = {2,5,10,9,8};
        int largest = LargestSmallest(number);
        System.out.println("Largest value is: "+largest);
    }
}
