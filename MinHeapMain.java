class MinHeap {

    int[] heap;
    int size;

    MinHeap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }

    int parent(int i) { return (i - 1) / 2; }
    int left(int i) { return 2 * i + 1; }
    int right(int i) { return 2 * i + 2; }

    void insert(int value) {
        if (size == heap.length) {
            System.out.println("Heap is full!");
            return;
        }
        heap[size] = value;
        size++;
        heapifyUp(size - 1);
        size--;
    }

    void heapifyUp(int index) {
        while (index > 0 && heap[parent(index)] > heap[index]) {
            int temp = heap[parent(index)];
            heap[parent(index)] = heap[index];
            heap[index] = temp;
            index = parent(index);
        }
    }
}

public class MinHeapMain {
    public static void main(String[] args) {
        MinHeap h = new MinHeap(10);
        h.insert(10);
        h.insert(5);
        h.insert(30);
        h.insert(40);
        h.insert(20);

        for (int i = 0; i < h.size; i++) {
            System.out.print(h.heap[i] + " ");
        }
    }
}
