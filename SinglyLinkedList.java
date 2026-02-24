class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}

class Function{
    static Node head;

    public static int count(){
        int count=0;
        Node temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }

    public static void addfirst(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }

    public static void insert(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
    }

    public static void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static boolean search(int key){
        Node temp=head;
        while(temp!=null){
            if(temp.data==key) return true;
            temp=temp.next;
        }
        return false;
    }

    public static void addind(int data,int index){
        if(index==0){
            addfirst(data);
            return;
        }
        Node newNode=new Node(data);
        Node temp=head;
        for(int i=0;temp!=null && i<index-1;i++){
            temp=temp.next;
        }
        if(temp==null){
            System.out.println("Out of bounds");
            return;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }

    public static void deleteind(int index){
        if(head==null){
            System.out.println("List empty");
            return;
        }
        if(index==0){
            head=head.next;
            return;
        }
        Node temp=head;
        for(int i=0;temp!=null && i<index-1;i++){
            temp=temp.next;
        }
        if(temp==null || temp.next==null){
            System.out.println("Out of bounds");
            return;
        }
        temp.next=temp.next.next;
    }

    public static void delete(int value){
        if(head==null){
            System.out.println("List empty");
            return;
        }
        if(head.data==value){
            head=head.next;
            return;
        }
        Node temp=head;
        while(temp.next!=null && temp.next.data!=value){
            temp=temp.next;
        }
        if(temp.next==null){
            System.out.println("Value not found");
            return;
        }
        temp.next=temp.next.next;
    }

    public static void swap(){
        Node pre=null;
        Node current=head;
        Node next;
        while(current!=null){
            next=current.next;
            current.next=pre;
            pre=current;
            current=next;
        }
        head=pre;
    }
}

public class SinglyLinkedList{
    public static void main(String[] args){
        Function.insert(10);
        Function.insert(20);
        Function.insert(30);
        Function.insert(40);
        Function.insert(50);
        System.out.println(Function.count());
        Function.display();
        Function.swap();
        Function.display();
        System.out.println(Function.search(30));
        Function.deleteind(4);
        Function.display();
        Function.delete(30);
        Function.display();
    }
}
