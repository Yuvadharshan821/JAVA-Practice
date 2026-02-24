class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}

class DoublyLL{
    private Node head;
    private Node tail;

    public void addlast(int data){
        Node newNode = new Node(data);
        if(tail == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void addfirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    public void forwardTraverse() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void backward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    public void deleteLast(){
        if(tail == null){
            System.out.println("LIST IS EMPTY!");
            return;
        }
        tail = tail.prev;
        if(tail != null){
            tail.next = null;
        } else {
            head = null;
        }
    }
    public void deleteFirst(){
    if(head == null){
        System.out.println("LIST IS EMPTY!");
        return;
    }
    head = head.next;
    if(head != null){
        head.prev = null;
    } else {
        tail = null;
    }
}

}

public class DoublyLinkedList{
    public static void main(String [] args){
        DoublyLL dll = new DoublyLL();
        dll.addfirst(10);
        dll.addlast(20);
        dll.addlast(30);
        dll.addlast(100);
        dll.addfirst(5);
        dll.addfirst(50);
        dll.addfirst(55);
        dll.deleteLast(); 
        dll.deleteFirst();
        dll.forwardTraverse();
        dll.backward();
    }
}

