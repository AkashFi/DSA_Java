import java.util.ArrayList;


public class StackUsingArrayList {
    public static class stackB{
        static ArrayList<Integer> list = new ArrayList<>();
        public static  boolean isEmpty(){
            return list.size() == 0;
        }
        // push
        public static void push(int data){
            list.add(data);
        }
        // pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        // peek
        public static int peek(){
            if(isEmpty()) {
                return -1;
            }
            return list.get(list.size()-1);
        }
        
    }
    
    public static void main(String[] args) {
        stackB s = new stackB();

        s.push(10);
        s.push(5);
        s.push(9);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }

    }
}
