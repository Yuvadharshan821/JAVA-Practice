class Maxheap01 {
    int[] heap;
    int size;
    Maxheap01(int capacity) {
        heap = new int[capacity];
        size = 0;
    }
    int parent(int i) { 
        return (i - 1) / 2; 
        }
    int leftChild(int i) {
         return 2 * i + 1; 
         }
    int rightChild(int i) {
         return 2 * i + 2; 
         }
    void insert(int value) {
        if (size == heap.length) {
            System.out.println("Heap is full!");
            return;
        }
        heap[size] = value;
        int i = size;
        size++;
        while (i > 0 && heap[i] > heap[parent(i)]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;
            i = parent(i);
        }
    }
    int extractMax() {
        if (size <= 0) {
            System.out.println("Heap is empty!");
            return -1;
        }
        int root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return root;
    }
    void heapify(int i) {
        int largest = i;
        int left = leftChild(i);
        int right = rightChild(i);
        if (left < size && heap[left] > heap[largest]) largest = left;
        if (right < size && heap[right] > heap[largest]) largest = right;
        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;
            heapify(largest);
        }
    }
    void printHeap() {
        for (int i = 0; i < size; i++) System.out.print(heap[i] + " ");
        System.out.println();
    }
}

class Maxheap {
    public static void main(String[] args) {
        Maxheap01 mh = new Maxheap01(10);
        mh.insert(20);
        mh.insert(5);
        mh.insert(30);
        mh.insert(40);
        mh.insert(10);
        mh.printHeap();
        System.out.println("Max extracted: " + mh.extractMax());
        mh.printHeap();
    }
}
