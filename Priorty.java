import java.util.PriorityQueue;
import java.util.Collections;

public class Priorty {
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(5);
        minHeap.add(2);
        minHeap.add(8);     
        System.out.println(minHeap.poll()); 
        System.out.println(minHeap);

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.add(5);
        maxHeap.add(2);
        maxHeap.add(8);
        System.out.println( maxHeap.poll());
        System.out.println(maxHeap);
    }
}