public class SubArray {

    public static void subArray(int num[]) {
        int totalpairs = 0;
        for(int i=0; i<num.length; i++) {
           int start = i;
           for(int j=i; j<num.length; j++) {
            int end = j;
            for(int k=start; k<=end; k++) {
                System.out.print(num[k]+" ");
                
            }
            totalpairs++;
            System.out.println();
           }
           System.out.println();
        }
        System.out.println("Total subarray: "+totalpairs);
        
    }
    public static void main(String[] args) {
        int number[] = {2,4,6,8,10};
        subArray(number);
        
    }
}
