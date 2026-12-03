import java.util.*;

public class StringCreat {
    public static void main(String[] args) {
        
        char ch[] = {'a','k','a','s','h'};

        String str = "akash";

        String str2 = new String("akash"); 

        Scanner sc = new Scanner(System.in);
        // String name;
        String name1;
        // name = sc.next(); // take only single word like akash shekhar it take only akash
        // System.out.println(name);
        name1 = sc.nextLine(); // take entire line
        System.out.println(name1);
        System.out.println(name1.length());

        

    }
}
