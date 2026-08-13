package Queue;

public class ImplementationUsingLinkedList {
  static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            next = null;
        }
    }
    static class Queue{
         Node head = null;
         Node tail = null;

        public  boolean isEmpty(){
            return head == null && tail == null;
        }

        //enqueue
        public  void add(int data){
            Node newNode = new Node(data);
          if(head == null && tail == null){
              head = newNode;
              tail = newNode;
              return;
          }
              tail.next = newNode;
              tail = newNode;


        }
        //dequeue
        public  int remove(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            int val = head.data;
            if(head == tail){
                tail = null;
            }
            head = head.next;
            return val;
        }
        // peek
        public  int peek(){
            if(isEmpty()){
                System.out.println("Queue is Empty");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(2);
        q.add(3);
        while(!q.isEmpty()){
            System.out.println(q.remove());
        }
    }
}
