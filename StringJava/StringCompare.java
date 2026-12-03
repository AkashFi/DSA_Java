public class StringCompare {
    public static void main(String[] args) {
        
        String s1 = "Akash";
        String s2 = "Akash";

        String s3 = new String("Akash");

        if(s1 == s2) {
            System.out.println("true");
        }else {
            System.out.println("false");
        }
        if(s1 == s3) {
            System.out.println("true");
        }else {
            System.out.println("false");
        }

        if(s1.equals(s3)) {
            System.out.println("true");
        }
    }
}
