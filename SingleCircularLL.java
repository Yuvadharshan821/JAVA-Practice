class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class circularll{
    private Node head = null;
    public void insertatend(int data){
        Node pc=new Node(data);
        if(head==null){
            head=pc;
            pc.next=head;
            return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=pc;
        pc.next=head;
}
    public void display(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        do{
            System.out.print(temp.data+"--->");
            temp=temp.next;
        }
        while(temp!=head);
        System.out.println(); 
}
public void insertAtHead(int data){
    Node pc=new Node(data);
    if(head==null){
        head=pc;
        pc.next=head;
        return;
    }
    Node temp=head;
    while(temp.next!=head){
        temp=temp.next;
    }
    temp.next=pc;
    pc.next=head;
    head=pc;
}
public void insertatposition(int data,int position){
    Node pc=new Node(data);
    if(position==0){
        insertAtHead(data);
        return;
    }
    Node temp=head;
    int count=0;
    while(count<position-1 && temp.next!=head){
        temp=temp.next;
        count++;
    }
    pc.next=temp.next;
    temp.next=pc;
}
public void deletefirst(){
    if(head == null){
        System.out.println("List is empty");
        return;
    }
    if(head.next== head){
        head=null;
        return;
    }
    Node temp=head;
    while(temp.next!=head){
        temp=temp.next;
    }
    temp.next=head.next;
    head=head.next;
}
public void deletebyposition(int position){
    if(head == null){
        System.out.println("List is empty");
        return;
    }
    if(position==0){
        deletefirst();
        return;
    }
    Node temp=head;
    int count=0;
    while(count<position-1 && temp.next!=head){
        temp=temp.next;
        count++;
    }
    if(temp.next==head){
        System.out.println("Position out of bounds");
        return;
    }
    temp.next=temp.next.next;
}
}
class circularllmain{
    public static void main(String args[]){
        circularll cll=new circularll();
        cll.insertatend(10);
        cll.insertatend(20);
        cll.insertatend(30);
        cll.display();
        cll.insertAtHead(5);
        cll.display();
        cll.insertatposition(15,0);
        cll.display();
        cll.deletefirst();
        cll.display();
        cll.deletebyposition(1);
        cll.display();

    }
}