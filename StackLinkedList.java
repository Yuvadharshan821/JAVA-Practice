class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Stack {
    private Node top;

    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    public int pop() {
        if (top == null) {
            System.out.println("NO DATA FOUND!");
            return -1;
        }
        int value = top.data;
        top = top.next;
        return value;
    }

    public int peek() {
        if (top == null) {
            System.out.println("STACK IS EMPTY!");
            return -1;
        }
        return top.data;
    }
    public int count() {
        int c = 0;
        Node temp = top;
        while (temp != null) {
            c++;
            temp = temp.next;
        }
        return c;
    }
    public boolean search(int key) {
        Node temp = top;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
 
public class StackLinkedList {
    public static void main(String args[]) {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(70);
        st.push(80);
        st.display();
        System.out.println("POPPED ELEMENT : "+st.pop());
        System.out.println("PEEK ELEMENT : "+st.peek());
        System.out.println(st.search(20));
        System.out.println(st.search(60));
        System.out.println("COUNT : "+st.count());
        st.display();
    }
}
