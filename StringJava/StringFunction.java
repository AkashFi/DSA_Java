public class StringFunction {

    public static void printLetter(String str) {
        for(int i=0; i<str.length(); i++) { // paranathesis is used after.length because it is a function
            System.out.print(str.charAt(i)+" ");
        }
    }
    public static void main(String[] args) {
        
      
        printLetter("I am a student in GL Bajaj");
    }
}
