class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;  
    }
}

class Queue {
    private Node front;
    private Node rear;
    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }
    public int dequeue() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return -1;
        }
        int value = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return value;
    }
    public int front() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return -1;
        }
        return front.data;
    }
    public void display() {
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.println("null");
    }
    public int count() {
        int c = 0;
        Node temp = front;
        while (temp != null) {
            c++;
            temp = temp.next;
        }
        return c;
    }
}

public class QueueLinkedList {
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.display();
        System.out.println("Dequeued: " + q.dequeue());
        q.display();
        System.out.println("Front element is: " + q.front());
        System.out.println("COUNT : " + q.count());
    }
}
