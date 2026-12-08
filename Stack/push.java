public class push{

    static class Stack{
        int arr[] = new int[5];
        int top = -1;

        void push(int data){
            if(top == arr.length-1){
                System.out.println("Stack is Full");
            }else{
                top++;
                arr[top] = data;
            }
        }
        void display(){
            if(top == -1){
                System.out.println("Stack is Empty");
            }else{
                for(int i=top; i>=0; i--) {
                    System.out.print(arr[i]+" ");
                }
            }
        }
    }
    public static void main(String args[]) {

        Stack s  = new Stack();

        s.push(5);
        s.push(6);
        s.push(2);
        s.push(1);
        s.display();
    }
}