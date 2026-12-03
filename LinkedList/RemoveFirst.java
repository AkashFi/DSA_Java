public class RemoveFirst {
    public class Node{
        int data;
        Node next;

        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size = 0;

    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;

        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    public void add(int idx, int data){
        Node newNode = new Node(data);
        
        Node temp = head;
        if(idx == 0){
            addFirst(data);
            return;
        }
        int i=0;
        while(i < idx-1){
            temp = temp.next;
            i++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }
    public int removeFirst(){
        if(size == 0){
            System.out.println("LL is Empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }
    public void print(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        RemoveFirst ll = new RemoveFirst();
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(5);
        ll.addFirst(6);
        ll.addFirst(1);
        ll.print();
        ll.add(2, 7);
        ll.print();
        ll.add(0, 9);
        ll.print();
        System.out.println(size);
        ll.add(4, 1);
        ll.print();
        System.out.println(size);
        ll.removeFirst();
        ll.print();
        System.out.println(size);
    }
}
