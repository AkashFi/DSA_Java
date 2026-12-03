public class PrefixMaxSubArray {

    public static void MaxSubArray(int num[]) {
        int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[num.length];

        prefix[0] = num[0];
        // Calculate prefix array
        for(int i=1; i<prefix.length; i++) {
            prefix[i] = prefix[i-1]+num[i];
        }
        
        for(int i=0; i<num.length; i++) {
           int start = i;
           for(int j=i; j<num.length; j++) {
               int end = j;
               currentSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];

               if(maxSum < currentSum) {
                maxSum = currentSum;
               }
           }
        }
        System.out.println("Max Subarray: "+maxSum);
        
    }
    public static void main(String[] args) {
        int number[] = {2,4,6,8,10};
        MaxSubArray(number);
        
    }
}
