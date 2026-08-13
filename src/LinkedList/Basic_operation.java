package LinkedList;

class Node{
    int data;
    Node next ;

    Node(int data){
        this.data= data;
        this.next=null;
    }
}
 class LinkedList {
    Node head;

    //Insertion At Beginning

    public void insertAtBeginning(int data){
        Node newNode = new Node(data);
        newNode.next=head;
        head = newNode;
    }
    //Insert at End
    public void insertAtEnd(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;
        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    //Insert at specific position
    public void insertAtPosition(int data,int position){
        Node newNode = new Node(data);
        if(position==0){
            newNode.next=head;
            head = newNode;
            return;
        }
        Node temp = head;
        for(int i=0;i<position-1;i++){
            if(temp==null)return;
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }
    //Delete from beginning
    public void deleteFromBeginning(){
        if(head==null)return;
        head = head.next;
    }
    //Delete from end
    public void deleteFromEnd(){
        if(head==null)return;
        if(head.next==null){
            head=null;
            return;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;
    }
    //Delete By Value
    public void deleteByValue(int value){
        if(head==null)return;
        if(head.data==value){
            head=head.next;
            return;
        }
        Node temp = head;
        while(temp.next != null && temp.next.data !=value){
            temp = temp.next;
        }
        if(temp.next!=null){
            temp.next = temp.next.next;
        }
    }
    //Peek first element
    public int peek(){
        if(head==null){
            System.out.println("List is empty");
            return -1;
        }
        return head.data;
    }
    //Peek last element
    public int peekLast(){
        if(head==null){
            System.out.println("List is empty");
            return -1;
        }
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        return temp.data;
    }
    //Search Element
    public boolean search(int key){
        Node temp = head;
        while(temp!=null){
            if(temp.data==key){
                return true;
            }
            temp = temp.next;
        }
        return false;
    }
    //Get size
    public int size(){
        int count =0;
        Node temp =head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    //Reverse linked list
    public void reverse(){
        Node prev = null;
        Node current = head;
        Node next = null;
        while(current!=null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        head = prev;
    }
    //Display linked list
    public void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + "->");
            temp= temp.next;
        }
        System.out.println("null");
    }
}
public class Basic_operation {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtBeginning(10);
        list.insertAtEnd(20);
        list.insertAtPosition(30,1);
        list.display();
    }

}
