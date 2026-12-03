public class SubString {

    public static String subString(String str , int si , int ei) {
        String substr = ""; // empty
        for(int i=si; i<ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }
    public static void main(String[] args) {
        String s = "HelloWorld";
        System.out.print(subString(s, 0, 5));
    }
}
